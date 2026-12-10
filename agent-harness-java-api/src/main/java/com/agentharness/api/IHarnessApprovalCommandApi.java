package com.agentharness.api;

import com.agentharness.api.dto.ApprovalActionResponseDTO;
import com.agentharness.api.response.Response;

public interface IHarnessApprovalCommandApi {

    Response<ApprovalActionResponseDTO> approve(String sessionId);
}
