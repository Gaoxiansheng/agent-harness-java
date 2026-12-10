package com.agentharness.trigger.service.command;

import com.agentharness.api.dto.ResolveRuntimeApprovalRequestDTO;
import com.agentharness.api.dto.ResolveRuntimeApprovalResponseDTO;
import com.agentharness.api.dto.RuntimeApprovalResponseDTO;
import com.agentharness.api.IRuntimeApprovalApi;
import com.agentharness.api.response.Response;
import com.agentharness.cases.approval.IRuntimeApprovalCase;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RuntimeApprovalApi implements IRuntimeApprovalApi {

    private final IRuntimeApprovalCase runtimeApprovalCase;

    public RuntimeApprovalApi(IRuntimeApprovalCase runtimeApprovalCase) {
        this.runtimeApprovalCase = runtimeApprovalCase;
    }

    public Response<List<RuntimeApprovalResponseDTO>> listPending() {
        return execute(runtimeApprovalCase::listPending);
    }

    public Response<ResolveRuntimeApprovalResponseDTO> resolve(
            String approvalId,
            ResolveRuntimeApprovalRequestDTO request
    ) {
        return execute(() -> runtimeApprovalCase.resolve(approvalId, request));
    }

    private <T> Response<T> execute(java.util.function.Supplier<T> action) {
        try {
            return Response.success(action.get());
        } catch (IllegalArgumentException exception) {
            return Response.invalidArgument(exception.getMessage());
        } catch (RuntimeException exception) {
            return Response.internalError(exception.getMessage());
        }
    }
}
