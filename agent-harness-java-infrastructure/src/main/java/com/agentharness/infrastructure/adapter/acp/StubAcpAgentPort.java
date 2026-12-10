package com.agentharness.infrastructure.adapter.acp;

import com.agentharness.domain.acp.adapter.port.IAcpAgentPort;
import com.agentharness.domain.acp.model.valobj.AcpPromptRequest;
import com.agentharness.domain.acp.model.valobj.AcpPromptResponse;
import com.agentharness.domain.acp.model.valobj.AcpSessionInfo;

/** Stub ACP agent port used when no ACP command is configured. */
public class StubAcpAgentPort implements IAcpAgentPort {
    @Override public AcpSessionInfo initialize(String cwd, String mcpConfig) {
        throw new IllegalStateException("ACP command not configured");
    }
    @Override public AcpPromptResponse prompt(AcpPromptRequest request) {
        throw new IllegalStateException("ACP command not configured");
    }
    @Override public void cancel(String sessionId) {}
    @Override public void dispose(String sessionId) {}
}
