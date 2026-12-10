package com.agentharness.api.dto;

public record SessionListRequestDTO(
        String workspaceId,
        int offset,
        int limit
) {
}
