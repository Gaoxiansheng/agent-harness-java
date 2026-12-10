package com.agentharness.api;

import com.agentharness.api.dto.StartWorkflowRequestDTO;
import com.agentharness.api.dto.WorkflowEventResponseDTO;
import com.agentharness.api.dto.WorkflowStartResponseDTO;
import com.agentharness.api.response.Response;
import java.util.function.Consumer;

public interface IWorkflowCommandApi {

    Response<WorkflowStartResponseDTO> start(StartWorkflowRequestDTO request);

    Response<WorkflowStartResponseDTO> startStreaming(
            StartWorkflowRequestDTO request,
            Consumer<WorkflowEventResponseDTO> eventSink
    );

    Response<Void> cancel(String runId, String reason);
}
