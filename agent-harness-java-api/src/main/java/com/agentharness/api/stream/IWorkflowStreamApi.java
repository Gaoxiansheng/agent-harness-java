package com.agentharness.api.stream;

import com.agentharness.api.dto.StartWorkflowRequestDTO;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

public interface IWorkflowStreamApi {

    SseEmitter stream(StartWorkflowRequestDTO request);
}
