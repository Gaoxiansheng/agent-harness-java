package com.agentharness.cases.task.submit.node;

import com.agentharness.api.dto.SubmitTaskRequestDTO;
import com.agentharness.api.dto.SubmitTaskResponseDTO;
import com.agentharness.cases.task.submit.factory.SubmitTaskDynamicContext;
import com.agentharness.cases.orchestration.AbstractStrategyRouter;

/**
 * 任务提交策略树节点的抽象基类。
 *
 * <p>调用流程：SubmissionRootNode → ProfileResolutionNode → ToolResolutionNode → PermissionCheckNode → EnqueueNode。</p>
 * <p>示例：提交一条任务后，先解析执行画像，再校验权限，最后进入待执行队列。</p>
 * @author gaojinxin
 */
public abstract class AbstractSubmitTaskNode
        extends AbstractStrategyRouter<SubmitTaskRequestDTO, SubmitTaskDynamicContext, SubmitTaskResponseDTO> {
}
