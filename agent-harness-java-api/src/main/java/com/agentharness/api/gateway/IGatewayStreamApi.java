package com.agentharness.api.gateway;

import com.agentharness.api.gateway.dto.GatewayStreamRequestDTO;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

public interface IGatewayStreamApi {

    SseEmitter stream(GatewayStreamRequestDTO request);
}
