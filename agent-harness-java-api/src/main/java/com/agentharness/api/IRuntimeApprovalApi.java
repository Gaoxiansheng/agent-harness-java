package com.agentharness.api;

import com.agentharness.api.dto.ResolveRuntimeApprovalRequestDTO;
import com.agentharness.api.dto.ResolveRuntimeApprovalResponseDTO;
import com.agentharness.api.dto.RuntimeApprovalResponseDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface IRuntimeApprovalApi {

    Response<List<RuntimeApprovalResponseDTO>> listPending();

    Response<ResolveRuntimeApprovalResponseDTO> resolve(
            String approvalId,
            ResolveRuntimeApprovalRequestDTO request
    );
}
