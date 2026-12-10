package com.agentharness.api;

import com.agentharness.api.dto.ActivatePluginRequestDTO;
import com.agentharness.api.dto.ActivatePluginResponseDTO;
import com.agentharness.api.dto.InstallPluginRequestDTO;
import com.agentharness.api.dto.InstallPluginResponseDTO;
import com.agentharness.api.dto.PluginLifecycleResponseDTO;
import com.agentharness.api.dto.RunPluginRequestDTO;
import com.agentharness.api.dto.RunPluginResponseDTO;
import com.agentharness.api.response.Response;

public interface IHarnessPluginCommandApi {

    Response<InstallPluginResponseDTO> installPlugin(InstallPluginRequestDTO request);

    Response<ActivatePluginResponseDTO> activatePlugin(ActivatePluginRequestDTO request);

    Response<RunPluginResponseDTO> runPlugin(RunPluginRequestDTO request);

    Response<PluginLifecycleResponseDTO> disablePlugin(String pluginId);

    Response<PluginLifecycleResponseDTO> enablePlugin(String pluginId);

    Response<PluginLifecycleResponseDTO> uninstallPlugin(String pluginId);
}
