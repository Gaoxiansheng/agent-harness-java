package com.agentharness.api;

import com.agentharness.api.dto.InstalledPluginResponseDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface IHarnessInstalledPluginQueryApi {

    Response<List<InstalledPluginResponseDTO>> listInstalledPlugins();
}
