package com.agentharness.domain.task.approval.model.valobj;

import com.agentharness.domain.shared.model.valobj.HarnessStatusEnumVO;

/**
 * ApprovalDecisionVO 表示ApprovalDecision的领域值对象。
 */
public record ApprovalDecisionVO(
        HarnessStatusEnumVO status,
        boolean approvalRequired,
        String reason
) {
}
