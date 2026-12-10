package com.agentharness.domain.session.event.model.valobj;

import com.agentharness.domain.model.entity.Message;
import com.agentharness.domain.llm.model.valobj.TokenUsage;

/**
 * AssistantMessagePayload 表示AssistantMessagePayload消息。
 */
public record AssistantMessagePayload(
        long turn,
        long step,
        Message message,
        TokenUsage usage
) {}
