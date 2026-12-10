package com.agentharness.api;

import com.agentharness.api.dto.DiscoverModelsRequestDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface IHarnessModelDiscoveryApi {

    Response<List<String>> discover(DiscoverModelsRequestDTO request);
}
