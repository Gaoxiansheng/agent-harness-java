package com.agentharness.api;

import com.agentharness.api.response.Response;
import java.util.Map;

/**
 * API for reading the effective harness configuration.
 */
public interface IHarnessConfigQueryApi {

    Response<Map<String, Object>> effectiveConfig();
}
