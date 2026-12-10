package com.agentharness.api;

import com.agentharness.api.dto.AvailableModelResponseDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface IHarnessRuntimeModelQueryApi {

    Response<List<AvailableModelResponseDTO>> queryAll();
}
