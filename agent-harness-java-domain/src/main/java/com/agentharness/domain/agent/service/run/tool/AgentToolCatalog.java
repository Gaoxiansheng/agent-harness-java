package com.agentharness.domain.agent.service.run.tool;

import com.agentharness.domain.agent.contract.outbound.UserQuestionGateway;
import com.agentharness.domain.agent.model.entity.AgentOptions;
import com.agentharness.domain.agent.service.ask.AskUserTool;
import com.agentharness.domain.agent.service.subagent.SubagentRegistry;
import com.agentharness.domain.agent.service.subagent.SubagentTool;
import com.agentharness.domain.goal.IGoalCommandService;
import com.agentharness.domain.goal.IGoalQueryService;
import com.agentharness.domain.jobs.IJobRegistryService;
import com.agentharness.domain.lsp.ILspService;
import com.agentharness.domain.plan.ExitPlanModeTool;
import com.agentharness.domain.plan.model.valobj.PlanModeState;
import com.agentharness.domain.plan.service.PlanModeService;
import com.agentharness.domain.schedule.IScheduleService;
import com.agentharness.domain.session.event.model.entity.SessionLog;
import com.agentharness.domain.session.IConversationQueryService;
import com.agentharness.domain.todo.service.TodoWriteService;
import com.agentharness.domain.todo.service.TodoWriteTool;
import com.agentharness.domain.tool.adapter.ToolRegistry;
import com.agentharness.domain.tool.fs.CwdResolvingFsPort;
import com.agentharness.domain.tool.fs.FsEditTool;
import com.agentharness.domain.tool.fs.FsGrepTool;
import com.agentharness.domain.tool.fs.FsReadImageTool;
import com.agentharness.domain.tool.fs.FsReadTool;
import com.agentharness.domain.tool.fs.FsSearchTool;
import com.agentharness.domain.tool.fs.FsWriteTool;
import com.agentharness.domain.tool.fs.StrReplaceEditorTool;
import com.agentharness.domain.tool.fs.adapter.port.IFsPort;
import com.agentharness.domain.tool.goal.GoalTools;
import com.agentharness.domain.tool.jobs.JobKillTool;
import com.agentharness.domain.tool.jobs.JobListTool;
import com.agentharness.domain.tool.jobs.JobOutputTool;
import com.agentharness.domain.tool.jobs.JobRunTool;
import com.agentharness.domain.tool.lsp.LspTool;
import com.agentharness.domain.tool.schedule.ScheduleTools;
import com.agentharness.domain.tool.session.SessionSearchTool;
import com.agentharness.domain.tool.shell.IShellExecutor;
import com.agentharness.domain.tool.shell.ShellExecuteTool;
import com.agentharness.domain.tool.plugin.PluginStatusTool;
import com.agentharness.domain.tool.terminal.TerminalTools;
import com.agentharness.domain.tool.web.WebFetchTool;
import com.agentharness.domain.tool.web.WebSearchTool;
import com.agentharness.domain.tool.web.adapter.port.IWebPort;
import com.agentharness.domain.skill.ISkillService;
import com.agentharness.domain.tool.skill.SkillTool;
import com.agentharness.domain.plugin.IPluginRuntimeService;
import com.agentharness.domain.plugin.registry.adapter.repository.IHarnessPluginRepository;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

public final class AgentToolCatalog {

    private final IShellExecutor shellExecutor;
    private final IFsPort fsPort;
    private final IShellExecutor unrestrictedShellExecutor;
    private final IFsPort unrestrictedFsPort;
    private final IWebPort webPort;
    private final PlanModeService planModeService;
    private final TodoWriteService todoWriteService;
    private final SubagentRegistry subagentRegistry;
    private final ISkillService skillService;
    private final IJobRegistryService jobRegistryService;
    private final IGoalQueryService goalQueryService;
    private final IGoalCommandService goalCommandService;
    private final IScheduleService scheduleService;
    private final ILspService lspService;
    private final IConversationQueryService conversationQueryService;
    private final com.agentharness.domain.terminal.adapter.port.ITerminalPort terminalPort;
    private final IHarnessPluginRepository pluginRepository;
    private final IPluginRuntimeService pluginRuntimeService;

    public AgentToolCatalog(
            IShellExecutor shellExecutor,
            IFsPort fsPort,
            IShellExecutor unrestrictedShellExecutor,
            IFsPort unrestrictedFsPort,
            IWebPort webPort,
            PlanModeService planModeService,
            TodoWriteService todoWriteService,
            SubagentRegistry subagentRegistry,
            ISkillService skillService,
            IJobRegistryService jobRegistryService,
            IGoalQueryService goalQueryService,
            IGoalCommandService goalCommandService,
            IScheduleService scheduleService,
            ILspService lspService,
            IConversationQueryService conversationQueryService,
            com.agentharness.domain.terminal.adapter.port.ITerminalPort terminalPort,
            IHarnessPluginRepository pluginRepository,
            IPluginRuntimeService pluginRuntimeService
    ) {
        this.shellExecutor = shellExecutor;
        this.fsPort = fsPort;
        this.unrestrictedShellExecutor = unrestrictedShellExecutor;
        this.unrestrictedFsPort = unrestrictedFsPort;
        this.webPort = webPort;
        this.planModeService = planModeService;
        this.todoWriteService = todoWriteService;
        this.subagentRegistry = subagentRegistry;
        this.skillService = skillService;
        this.jobRegistryService = jobRegistryService;
        this.goalQueryService = goalQueryService;
        this.goalCommandService = goalCommandService;
        this.scheduleService = scheduleService;
        this.lspService = lspService;
        this.conversationQueryService = conversationQueryService;
        this.terminalPort = terminalPort;
        this.pluginRepository = pluginRepository;
        this.pluginRuntimeService = pluginRuntimeService;
    }

    public ToolRegistry createRegistry(AgentToolContext context, ToolRegistry sharedRegistry) {
        InMemoryToolRegistry localRegistry = new InMemoryToolRegistry();
        AtomicReference<PlanModeState> planState =
                new AtomicReference<>(new PlanModeState.Off());
        java.util.function.Supplier<AgentOptions> optionsSupplier = context.optionsSupplier();
        IShellExecutor effectiveShellExecutor = unrestrictedShellExecutor == null || optionsSupplier == null
                ? shellExecutor
                : new ApprovalAwareShellExecutor(shellExecutor, unrestrictedShellExecutor, optionsSupplier);
        IFsPort effectiveFsPort = unrestrictedFsPort == null || optionsSupplier == null
                ? fsPort
                : new ApprovalAwareFsPort(fsPort, unrestrictedFsPort, optionsSupplier);

        // cwd 感知：fsPort 是全局单例（baseDir=进程目录），相对路径必须解析到 Agent
        // 自己的工作目录，否则 fs_write 写出的文件与前端按会话 cwd 找的路径对不上；
        // cwdRef 支持热更新，Agent 实例复用且换工程目录时由 AgentRunFactory.updateCwd 刷新
        IFsPort agentFsPort = new CwdResolvingFsPort(effectiveFsPort, context.cwdRef() != null
                ? context.cwdRef()
                : new java.util.concurrent.atomic.AtomicReference<>(context.cwd()));
        // 写文件类工具自行把相对路径解析到 cwd（绝对路径透传），并按绝对路径登记产物
        java.util.function.Supplier<String> cwdSupplier = context.cwdRef() != null
                ? context.cwdRef()::get
                : () -> context.cwd();

        localRegistry.register(new TodoWriteTool(context.session(), false, todoWriteService));
        localRegistry.register(new AskUserTool(context.userQuestions(), context.agentId()));
        localRegistry.register(new ExitPlanModeTool(context.session(), planState, planModeService));
        localRegistry.register(new ShellExecuteTool(
                effectiveShellExecutor,
                context.cwd()));
        localRegistry.register(new FsReadTool(agentFsPort));
        localRegistry.register(new FsWriteTool(
                agentFsPort, cwdSupplier));
        localRegistry.register(new FsSearchTool(agentFsPort));
        localRegistry.register(new StrReplaceEditorTool(
                agentFsPort, cwdSupplier));
        localRegistry.register(new FsGrepTool(agentFsPort));
        localRegistry.register(new FsReadImageTool(agentFsPort));
        localRegistry.register(new FsEditTool(
                agentFsPort, cwdSupplier));
        localRegistry.register(new PluginStatusTool(pluginRepository, pluginRuntimeService));
        localRegistry.register(new WebSearchTool(webPort));
        localRegistry.register(new WebFetchTool(webPort));
        if (lspService != null) {
            localRegistry.register(new LspTool(lspService, agentFsPort));
        }
        if (terminalPort != null) {
            localRegistry.register(new TerminalTools.Open(terminalPort));
            localRegistry.register(new TerminalTools.Send(terminalPort));
            localRegistry.register(new TerminalTools.Read(terminalPort));
            localRegistry.register(new TerminalTools.Close(terminalPort));
            localRegistry.register(new TerminalTools.ListSessions(terminalPort));
        }
        if (jobRegistryService != null) {
            localRegistry.register(new JobRunTool(jobRegistryService, shellExecutor, context.sessionId(), context.cwd()));
            localRegistry.register(new JobListTool(jobRegistryService, context.sessionId()));
            localRegistry.register(new JobOutputTool(jobRegistryService, context.sessionId()));
            localRegistry.register(new JobKillTool(jobRegistryService, context.sessionId()));
        }
        if (context.session() != null) {
            if (goalQueryService != null) {
                localRegistry.register(new GoalTools.Get(goalQueryService, context.sessionId()));
            }
            if (goalCommandService != null) {
                localRegistry.register(new GoalTools.Create(goalCommandService, context.sessionId()));
                localRegistry.register(new GoalTools.Update(goalCommandService, context.sessionId()));
            }
            if (scheduleService != null) {
                localRegistry.register(new ScheduleTools.Create(scheduleService, context.sessionId()));
                localRegistry.register(new ScheduleTools.ListAll(scheduleService, context.sessionId()));
                localRegistry.register(new ScheduleTools.Delete(scheduleService, context.sessionId()));
            }
        }
        if (conversationQueryService != null) {
            localRegistry.register(new SessionSearchTool(conversationQueryService));
        }
        if (skillService != null) {
            localRegistry.register(new SkillTool(skillService, context.cwd()));
        }

        if (subagentRegistry != null && !subagentRegistry.listProviderNames().isEmpty()) {
            String providerName = subagentRegistry.listProviderNames().get(0);
            localRegistry.register(new SubagentTool(
                    subagentRegistry, providerName, "subagent", context.optionsSupplier()));
        }

        return new CompositeToolRegistry(localRegistry, sharedRegistry);
    }

    public record AgentToolContext(
            String agentId,
            String sessionId,
            String cwd,
            SessionLog session,
            UserQuestionGateway userQuestions,
            Supplier<AgentOptions> optionsSupplier,
            java.util.concurrent.atomic.AtomicReference<String> cwdRef
    ) {
        public AgentToolContext(
                String agentId,
                String sessionId,
                String cwd,
                SessionLog session,
                UserQuestionGateway userQuestions,
                Supplier<AgentOptions> optionsSupplier
        ) {
            this(agentId, sessionId, cwd, session, userQuestions, optionsSupplier, null);
        }

        public AgentToolContext(
                String agentId,
                String sessionId,
                String cwd,
                SessionLog session,
                UserQuestionGateway userQuestions
        ) {
            this(agentId, sessionId, cwd, session, userQuestions, () -> null, null);
        }
    }
}
