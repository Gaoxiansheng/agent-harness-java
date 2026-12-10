package com.agentharness.api;

import com.agentharness.api.dto.ActivateModelSettingRequestDTO;
import com.agentharness.api.dto.ModelSettingResponseDTO;
import com.agentharness.api.dto.SaveModelSettingRequestDTO;
import com.agentharness.api.response.Response;

public interface IHarnessModelSettingCommandApi {

    Response<ModelSettingResponseDTO> save(SaveModelSettingRequestDTO request);

    /**
     * 删除模型设置。
     *
     */
    Response<Void> delete(String channelCode);

    /**
     * 将指定模型渠道切换为当前生效渠道。
     */
    Response<ModelSettingResponseDTO> activate(ActivateModelSettingRequestDTO request);
}
