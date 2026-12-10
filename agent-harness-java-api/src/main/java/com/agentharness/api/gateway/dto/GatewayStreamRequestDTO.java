package com.agentharness.api.gateway.dto;

import com.agentharness.api.dto.AgentMessageRequestDTO;
import com.agentharness.api.dto.StartWorkflowRequestDTO;

public record GatewayStreamRequestDTO(
        String source,
        AgentMessageRequestDTO agent,
        StartWorkflowRequestDTO workflow
) {
    public GatewayStreamRequestDTO {
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("source must be non-blank");
        }
    }
}
