package com.agentharness.api.dto;

public record ResolveRuntimeApprovalResponseDTO(boolean resolved, String verdict, String error) {}
