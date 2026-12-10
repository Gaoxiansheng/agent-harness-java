package com.agentharness.trigger.service.command;

import com.agentharness.api.dto.StartWorkflowRequestDTO;
import com.agentharness.api.dto.WorkflowEventResponseDTO;
import com.agentharness.api.dto.WorkflowStartResponseDTO;
import com.agentharness.api.IWorkflowCommandApi;
import com.agentharness.api.response.Response;
import com.agentharness.cases.workflow.IWorkflowCase;
import java.util.function.Consumer;
import org.springframework.stereotype.Service;

@Service
public class WorkflowCommandApi implements IWorkflowCommandApi {

    private final IWorkflowCase workflowCase;

    public WorkflowCommandApi(IWorkflowCase workflowCase) {
        this.workflowCase = workflowCase;
    }

    public Response<WorkflowStartResponseDTO> start(StartWorkflowRequestDTO request) {
        return execute(() -> workflowCase.start(request));
    }

    public Response<WorkflowStartResponseDTO> startStreaming(
            StartWorkflowRequestDTO request,
            Consumer<WorkflowEventResponseDTO> eventSink
    ) {
        return execute(() -> workflowCase.startStreaming(request, eventSink));
    }

    public Response<Void> cancel(String runId, String reason) {
        return execute(() -> {
            workflowCase.cancel(runId, reason);
            return null;
        });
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
