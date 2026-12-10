package com.agentharness.api;

import com.agentharness.api.dto.PendingApprovalResponseDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface IHarnessApprovalQueryApi {

    Response<List<PendingApprovalResponseDTO>> listPendingApprovals(int limit);
}
