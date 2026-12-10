package com.agentharness.cases.session;

import com.agentharness.api.dto.SessionDetailRequestDTO;
import com.agentharness.api.dto.SessionListRequestDTO;
import com.agentharness.api.dto.SessionQueryResponseDTO;

import java.util.List;

/**
 * 会话查询用例。
 *
 * <p>调用流程：Controller/API → 会话用例 → SessionQueryService/SessionRebuilderService → SessionEventStore。</p>
 * <p>示例：按 sessionId 查询事件后，可重建完整消息时间线。</p>
 * @author gaojinxin
 */
public interface ISessionQueryCase {

    List<SessionQueryResponseDTO> querySessionList(SessionListRequestDTO query);

    SessionQueryResponseDTO querySessionDetail(SessionDetailRequestDTO query);
}
