package com.agentharness.api;

import com.agentharness.api.dto.ModelSettingResponseDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface IHarnessModelSettingQueryApi {

    Response<List<ModelSettingResponseDTO>> queryAll();
}
