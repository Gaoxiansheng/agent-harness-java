package com.agentharness.api;

import com.agentharness.api.dto.GoalCommandRequestDTO;
import com.agentharness.api.dto.GoalViewResponseDTO;
import com.agentharness.api.response.Response;

public interface IGoalCommandApi {

    Response<GoalViewResponseDTO> apply(String sessionId, GoalCommandRequestDTO request);
}
