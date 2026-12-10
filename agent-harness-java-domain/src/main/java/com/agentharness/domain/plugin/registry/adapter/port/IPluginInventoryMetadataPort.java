package com.agentharness.domain.plugin.registry.adapter.port;

import com.agentharness.domain.plugin.registry.model.entity.HarnessPluginEntity;
import com.agentharness.domain.plugin.registry.model.valobj.PluginInventoryMetadataVO;
import java.util.Optional;

public interface IPluginInventoryMetadataPort {

    Optional<PluginInventoryMetadataVO> read(HarnessPluginEntity plugin);
}
