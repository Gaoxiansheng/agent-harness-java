package com.agentharness.api;

import com.agentharness.api.dto.TerminalOpenRequestDTO;
import com.agentharness.api.dto.TerminalSendRequestDTO;
import com.agentharness.api.dto.TerminalSendResponseDTO;
import com.agentharness.api.dto.TerminalSessionResponseDTO;
import com.agentharness.api.response.Response;

public interface ITerminalCommandApi {

    Response<TerminalSessionResponseDTO> open(TerminalOpenRequestDTO request);

    Response<TerminalSendResponseDTO> send(String sessionId, TerminalSendRequestDTO request);

    Response<TerminalSessionResponseDTO> close(String sessionId);
}
