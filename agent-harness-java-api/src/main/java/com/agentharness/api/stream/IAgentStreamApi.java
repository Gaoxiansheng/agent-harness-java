package com.agentharness.api.stream;

import com.agentharness.api.dto.AgentMessageRequestDTO;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

public interface IAgentStreamApi {

    SseEmitter sendMessageStreaming(AgentMessageRequestDTO request);
}
