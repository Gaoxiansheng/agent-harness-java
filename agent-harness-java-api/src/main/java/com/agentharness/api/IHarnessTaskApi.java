package com.agentharness.api;

import com.agentharness.api.dto.SubmitTaskRequestDTO;
import com.agentharness.api.dto.SubmitTaskResponseDTO;
import com.agentharness.api.response.Response;

public interface IHarnessTaskApi {
    Response<SubmitTaskResponseDTO> submitTask(SubmitTaskRequestDTO request);
}
