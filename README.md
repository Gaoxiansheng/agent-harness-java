![Agent Harness Java](docs/images/banner.svg)

# Agent Harness Java

[![Java 17](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![Spring Boot 3.3.2](https://img.shields.io/badge/Spring%20Boot-3.3.2-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.9%2B-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![DDD Architecture](https://img.shields.io/badge/Architecture-DDD-4F8DF7)](docs/DESIGN-NOTES.md)
[![SSE streaming](https://img.shields.io/badge/Streaming-SSE-26C6A9)](http://127.0.0.1:8090/)
[![Build](https://img.shields.io/badge/Build-Maven%20package-2E7D32)](#本地快速开始)

> **一句话：把大模型从“能聊天”变成“能干活”。**  
> Agent Harness Java 是一个基于 **Java 17 + Spring Boot 3.3 + DDD 分层** 的插件化智能体框架，统一组织模型调用、ReAct 执行、工具调度、权限审批、插件扩展、会话管理与全链路轨迹观测，并自带一个可直接上手的 Web 控制台。

如果你厌倦了每个项目都重写一遍“模型调用 → 工具调用 → 结果回填 → 会话管理 → 流式输出”的胶水代码，这个项目就是为你准备的：**它把 Agent 运行时该有的骨架、边界和可观测性都提前搭好了。**

---

## 为什么值得你试试

| 你关心的问题 | 本项目给出的答案 |
| --- | --- |
| 模型厂商一变就要改代码？ | 渠道模板 + 端口适配，OpenAI 兼容 / Anthropic / Ollama / 自定义渠道统一配置 |
| 工具来源太多不好管？ | 内置工具、Java 插件工具、MCP 工具走同一条执行路径，统一 Schema、Hook、审计 |
| Agent 乱调工具怎么办？ | 读 / 写 / 命令 / 网络四类权限边界 + 运行审批 + 工具级审批 |
| 跑完不知道发生了什么？ | 轨迹视图提供统计条、Input / Model / Tools 三泳道时间线、步骤明细与 Session log 导出 |
| 插件装上就卸不干净？ | 插件注册支持逆序、幂等撤销；启动失败时回滚已注册的工具、Hook 与提示词 |
| 上下文越聊越爆？ | 会话事件完整留痕，发给模型的上下文由“摘要 + 近期消息”组合并按预算裁剪，且保持工具调用与结果配对 |
| Java 生态不好接 AI？ | 原生 Maven 多模块、Spring Boot 起点、Java SPI 插件、A2A / ACP / 协作接口 |

---

## 界面速览

> 所有截图来自本地控制台，启动后即可获得同样界面。

| 对话与会话 | 执行轨迹 |
| --- | --- |
| ![对话控制台](docs/images/01-chat-console.png) | ![执行轨迹时间线](docs/images/02-trace-timeline.png) |
| **多会话、SSE 流式回复、模型选择、请求审批模式、Session log 导出** | **耗时 / Turn / Tool / Event 统计，Input / Model / Tools 三泳道时间线，逐步事件明细** |

| 模型配置 | 插件管理 |
| --- | --- |
| ![模型配置](docs/images/03-model-settings.png) | ![插件管理](docs/images/04-plugin-management.png) |
| **渠道模板自动填充 Base URL / 协议，支持同步模型、手动录入、多模型启用切换** | **JAR / POM 安装、自动解析 manifest、安装 / 运行 / 禁用 / 失败状态、参数配置** |

| Agent 预设 | 权限边界 |
| --- | --- |
| ![Agent 预设](docs/images/05-agent-presets.png) | ![权限边界](docs/images/06-permission-boundary.png) |
| **默认助手、代码专家、文档写手等预设，可直接编辑 system prompt** | **只读 / 标准 / 完全开放三档，按 read / write / exec / network 精细控制工具边界** |

---

## 它是什么：一套可复用的 Agent 运行时

这不是一个“调用大模型 API 的 Demo”，而是一套把 Agent 运行期关注点拆开的工程骨架：

```mermaid
flowchart TB
    UI["Web 控制台 / HTTP / SSE"] --> TR["Trigger 入口层"]
    TR --> API["API + Case 编排"]
    API --> AG["ReAct Agent 执行器"]
    AG --> LLM["模型端口与适配器<br/>OpenAI 兼容 / Anthropic / Ollama"]
    AG --> TOOL["统一工具执行路径"]
    TOOL --> BUILTIN["内置工具<br/>文件 / Shell / Web / 终端 / 工作区"]
    TOOL --> PLUGIN["Java SPI 插件"]
    TOOL --> MCP["MCP 工具"]
    TOOL --> SKILL["Skills / 子代理"]
    AG --> SESSION["会话事件与上下文"]
    SESSION --> DB["MySQL 持久化"]
    AG --> TRACE["轨迹与审批审计"]
    TRACE --> UI
```

运行一轮任务时，框架会完成：**构建上下文 → 请求模型 → 解析工具调用 → 按权限审批 → 执行工具 → 回填结果 → 判断是否继续 → 记录轨迹事件**。循环对“正常完成、步数耗尽、异常、用户取消”都有明确出口。

---

## 核心功能

### 1. Agent 执行与编排

- ReAct 主线：模型生成、工具调用、结果回填、多轮推进。
- 步数限制、运行超时与**协作式取消**（前端停止接收与后端真正终止分别处理）。
- Goal / Workflow / Task / Job / Schedule 编排入口，支持目标状态与后台任务。
- 多会话管理：新建、切换、历史重建、导出 Session log。

### 2. 模型接入

- 可视化配置渠道、Base URL、API Key、默认模型。
- 内置渠道模板：OpenAI、Google Gemini（OpenAI 兼容）、xAI Grok、通义千问、智谱 GLM、豆包、Moonshot Kimi、SiliconFlow、Anthropic Claude、Ollama 本地、自定义 OpenAI 兼容渠道。
- 支持从上游**同步模型列表**或手动录入；多个模型可启用 / 停用 / 切换。
- 模型调用走端口 + 适配器，业务代码不绑定厂商 SDK。

### 3. 插件与工具生态

- Java 插件：Maven Archetype 快速生成工程，SPI + ClassLoader 加载，自动发现工具与提示词。
- 支持 JAR 上传与 POM 配置安装，自动解析 `META-INF/plugin.yaml`，可查看安装 / 运行 / 禁用 / 失败状态。
- 工具来源统一归一：内置工具、插件工具、MCP 工具共享名称、输入 Schema 与执行入口。
- 执行前后 Hook：前置拦截可拒绝工具执行，后置 Hook 负责审计与记录。
- MCP 支持 stdio 与 streamable-http；Node Bridge 为可选能力，默认关闭。

### 4. 权限、审批与治理

- 四类权限边界：`read` / `write` / `exec` / `network`。
- 三档权限预设：只读、标准、完全开放。
- 两种审批模式：**请求审批**（敏感操作需手动允许）与**帮我审批**（自动放行）。
- 默认对 `web`、`shell_execute`、`fs_write`、`plugin.run`、`subprocess.spawn` 要求审批。
- 默认只监听 `127.0.0.1:8090`，模型密钥、数据库密码等通过环境变量注入。

### 5. 可观测性与会话

- 轨迹视图：统计条 + 三泳道时间线 + 步骤明细 + 关键字搜索。
- 追加式事件记录，保留输入、模型回复、工具调用与结果、审批请求、错误事件。
- 完整审计日志与模型上下文是两种视图：原始事件不丢失，上下文按预算压缩。
- 工具目录与工具 Profile 绑定，便于按场景控制可用工具。

### 6. 协议与集成

- HTTP + SSE 流式接口，前端原生 JavaScript，无额外构建步骤。
- A2A / Agent Card、Digital Human、Collaboration Room 等协议与协作入口。
- Workspace、Terminal、Goal、Task、Approval、Session、Plugin、Model Setting 等 REST API。
- Skills、ACP / 子代理、LSP、代码运行时、E2B、定时任务等扩展模块。

---

## 技术亮点

1. **DDD 七模块边界清晰**  
   `api / case / domain / infrastructure / trigger / types / app` 分层，依赖方向明确；领域层保留端口，基础设施层实现适配器。

2. **ReAct 循环的显式状态机**  
   工具结果携带调用 ID 与请求对应；正常结束、步数耗尽、异常、用户取消四类出口都有处理，避免“停不下来”的 Agent。

3. **可撤销的插件生命周期**  
   一次启动注册多个工具、提示词与 Hook 时，撤销动作保存在生命周期上下文中，失败或停止时逆序清理且可重复调用。

4. **统一工具执行路径 + Hook 治理**  
   不同来源的工具归一为同一执行入口，前置 Hook 可真正阻断调用，后置 Hook 负责审计；并行工具结果按调用 ID 关联。

5. **事件记录与上下文压缩分离**  
   原始事件用于精确审计，摘要 + 近期消息用于模型请求；压缩时不拆散工具请求与结果，保护关键约束。

6. **SSE 流式 + 轨迹可重建**  
   实时输出与轨迹事件同步记录，断线重连后可基于事件游标恢复展示；轨迹时间线精确到 Input / Model / Tools 三段。

7. **安全默认而非事后补救**  
   环回监听、密钥环境变量化、敏感工具审批、MCP / Node 默认关闭、权限四分模型，让“能跑”与“敢用”之间少一道坎。

8. **不绑定模型厂商**  
   渠道模板 + OpenAI 兼容协议 + Anthropic / Ollama 适配器，切换模型 mostly 是配置问题，而不是重构问题。

---

## 技术栈

| 层次 | 技术 |
| --- | --- |
| 语言与构建 | Java 17、Maven 3.9+ |
| 应用框架 | Spring Boot 3.3.2、Spring MVC、MyBatis 3.0.4 |
| 存储 | MySQL（默认）、H2（仅测试）、追加式事件存储 |
| 交互 | SSE 流式响应、原生 JavaScript 控制台、Markdown 渲染 |
| Agent 内核 | ReAct 循环、工具调用、审批、Hook、上下文压缩、会话事件 |
| 扩展 | Java SPI / ClassLoader、Maven Archetype、MCP、Skills、ACP / 子代理、A2A |
| 部署 | Dockerfile 多阶段构建，JAR 独立运行 |
| 质量 | Maven 多模块编译、架构测试、Gitleaks 密钥扫描 |

---

## 它能支撑什么

| 场景 | 怎么用这个项目 |
| --- | --- |
| **研发助手** | 接代码专家预设，配合文件、Shell、终端、LSP 与工作区工具完成编码、调试与仓库操作 |
| **企业知识助手** | 用会话、Skills、工具目录与文档工具承载内部知识检索和问答 |
| **流程自动化** | 用 Goal / Workflow / Task / Schedule 编排多步任务，敏感动作走审批与权限边界 |
| **工具平台** | 把内部系统封装成 Java 插件或 MCP Server，统一注册、配置、审计与启停 |
| **多智能体实验** | 借助 A2A、Agent Card、Collaboration Room、ACP / 子代理探索协作式任务 |
| **教学与研究** | 阅读 DDD 分层、ReAct 循环、插件回滚、上下文压缩与 SSE 轨迹的真实实现 |

它的作用是**替你承担 Agent 运行时的共性复杂度**，让你把精力放在领域工具、提示词和业务规则上。

---

## 本地快速开始

### 前置条件

- JDK 17、Maven 3.9+
- MySQL，并创建数据库 `agent_harness_java`（表结构由 `schema.sql` 初始化）
- 一个可用的大模型服务与 API Key
- Node.js 仅在启用 Node Bridge / Node 示例插件时需要

### 1. 构建与启动

```bash
# 进入项目根目录
mvn -B package -DskipTests

export LLM_BASE_URL='https://api.openai.com/v1'
export LLM_DEFAULT_MODEL='gpt-4o-mini'
export LLM_API_KEY='your-model-api-key'
export DB_URL='jdbc:mysql://127.0.0.1:3306/agent_harness_java?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true'
export DB_USERNAME='root'
export DB_PASSWORD='your-local-db-password'

java -jar agent-harness-java-app/target/agent-harness-java-app.jar \
  --spring.profiles.active=standalone
```

Windows PowerShell 请用 `$env:LLM_API_KEY='...'` 形式设置环境变量；Spring Boot 不会自动读取根目录的 `.env` 文件，请参考 `.env.example`。

启动后打开 **<http://127.0.0.1:8090/>**。

### 2. 在控制台里用起来

1. 进入 **设置 → 模型配置**，选择渠道模板或手动填写 Base URL / API Key，点击“同步模型”或手动录入，启用一个模型。
2. 回到对话页，选择模型，输入问题；可在输入框旁切换“请求审批 / 帮我审批”。
3. 进入 **设置 → 预设**，选择“默认助手 / 代码专家 / 文档写手”，或编辑自己的 system prompt。
4. 进入 **设置 → 插件管理**，通过 JAR 或 POM 安装插件；系统会自动解析 manifest 并注册工具。
5. 进入 **设置 → 权限**，按 `read / write / exec / network` 调整工具边界。
6. 切到 **轨迹** 标签，查看本轮任务的耗时、Turn、事件与三泳道时间线；右上角可导出 Session log。

### 3. 用 API 调用

```bash
curl -N http://127.0.0.1:8090/api/agent/stream \
  -H 'Content-Type: application/json' \
  -d '{"agentId":"demo","message":"介绍你的工具能力"}'
```

更多接口位于 `/api/harness/settings/models`、`/api/harness/plugins`、`/api/harness/approvals`、`/api/harness/console` 等路径。

### 4. Docker 方式

```bash
docker build -t agent-harness-java .
docker run --rm -p 8090:8090 \
  -e LLM_BASE_URL='https://api.openai.com/v1' \
  -e LLM_DEFAULT_MODEL='gpt-4o-mini' \
  -e LLM_API_KEY='your-model-api-key' \
  -e DB_URL='jdbc:mysql://host.docker.internal:3306/agent_harness_java?useSSL=false&allowPublicKeyRetrieval=true' \
  -e DB_USERNAME='root' \
  -e DB_PASSWORD='your-local-db-password' \
  agent-harness-java
```

> 若 Windows 路径过长，可使用 `git -c core.longpaths=true clone <仓库地址>`。

---

## 工程结构

```text
agent-harness-java-app/              # 启动装配、配置、表结构与静态控制台
agent-harness-java-trigger/          # HTTP / SSE / A2A 等入口
agent-harness-java-api/              # Facade 接口与 DTO
agent-harness-java-case/             # 对话、任务与应用编排
agent-harness-java-domain/           # Agent、工具、插件、会话、权限等领域能力
agent-harness-java-infrastructure/   # 模型、持久化、执行环境等适配器
agent-harness-java-types/            # 插件契约与通用类型
plugins/                              # Java 插件示例与 Maven Archetype
skills/                               # 运行时技能资源
docs/                                 # 设计笔记、验证与发布说明
```

---

## 运行边界与生产化建议

这是一个**通用 Agent Harness 参考实现**，适合代码阅读、本地运行与技术交流。公开版本默认：

- 只监听本机回环地址；
- 外部 MCP 与 Node 示例插件默认关闭；
- 模型密钥、数据库密码等通过环境变量提供；
- 示例 Java 插件由 Maven 从源码构建，不依赖仓库内预编译 JAR。

如果要用于生产，请结合场景补齐：**认证与多租户、执行隔离与沙箱、密钥管理、集群协调、审计留存与回放、限流与成本控制**。这些是刻意留出的工程边界，而不是已完成的承诺。

`mvn package -DskipTests` 会编译测试源码但不执行测试；完整测试可用 `mvn test -DskipTests=false`，部分用例需要本地进程或网络环境。已完成的公开验证见 [发布验证](docs/VALIDATION.md)。

---

## 继续阅读

- [核心机制与设计思考](docs/DESIGN-NOTES.md) — 插件回滚、ReAct 终止、工具治理与上下文压缩
- [实践验证清单](docs/PRACTICE-CHECKLIST.md) — 建议在授权环境完成的实验
- [发布验证](docs/VALIDATION.md) — 构建、控制台、接口与密钥扫描结果
- [发布说明](docs/PUBLICATION.md) — 配置与公开范围
- [版权与第三方依赖](docs/ATTRIBUTION.md)

如果这套骨架帮你少写了一遍 Agent 胶水代码，欢迎 Star、Fork 或提 Issue —— 你最想补的能力，可能就是下一个版本的方向。
