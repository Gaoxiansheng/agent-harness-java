package com.agentharness.api;

import com.agentharness.api.dto.ConversationMessageResponseDTO;
import com.agentharness.api.dto.ConversationSessionSummaryResponseDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface IHarnessConsoleQueryApi {

    Response<List<ConversationSessionSummaryResponseDTO>> listRecentSessions(int limit, int offset);

    Response<List<ConversationMessageResponseDTO>> listMessages(String sessionId);
}
