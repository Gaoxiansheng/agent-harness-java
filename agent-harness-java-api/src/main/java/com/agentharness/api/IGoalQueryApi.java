package com.agentharness.api;

import com.agentharness.api.dto.GoalViewResponseDTO;
import com.agentharness.api.response.Response;

public interface IGoalQueryApi {

    Response<GoalViewResponseDTO> getGoal(String sessionId);
}
