package com.agentharness.api;

import com.agentharness.api.dto.InstalledPluginResponseDTO;
import com.agentharness.api.dto.PluginInventoryResponseDTO;
import com.agentharness.api.dto.QueryPluginStatusResponseDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface IHarnessPluginQueryApi {

    Response<List<InstalledPluginResponseDTO>> listInstalledPlugins();

    Response<PluginInventoryResponseDTO> listPluginInventory();

    Response<QueryPluginStatusResponseDTO> queryPluginStatus(String pluginId);
}
