package com.agentharness.api;

import com.agentharness.api.dto.TerminalReadResponseDTO;
import com.agentharness.api.dto.TerminalSessionResponseDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface ITerminalQueryApi {

    Response<List<TerminalSessionResponseDTO>> listSessions();

    Response<TerminalReadResponseDTO> read(String sessionId, int maxChars);
}
