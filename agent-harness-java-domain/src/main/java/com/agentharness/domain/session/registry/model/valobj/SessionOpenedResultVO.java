package com.agentharness.domain.session.registry.model.valobj;

import com.agentharness.domain.shared.model.valobj.HarnessStatusEnumVO;
import java.time.Instant;

/**
 * Returns the result of opening one session.
 *
 * <p>调用流程：事件写入 SessionEventLog → 事件溯源重建会话 → 查询或恢复。</p>
 * <p>示例：追加用户消息、模型消息和工具结果事件后，可按序号回放完整对话。</p>
 * @author gaojinxin
 */
public record SessionOpenedResultVO(
        String sessionId,
        String resolvedChannelCode,
        String resolvedModel,
        HarnessStatusEnumVO status,
        Instant acceptedAt
) {
}
