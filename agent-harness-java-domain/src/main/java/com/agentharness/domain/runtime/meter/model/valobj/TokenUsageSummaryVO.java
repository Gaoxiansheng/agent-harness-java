package com.agentharness.domain.runtime.meter.model.valobj;

import com.agentharness.domain.llm.model.valobj.TokenUsage;

public record TokenUsageSummaryVO(
        String sessionId,
        long modelCalls,
        TokenUsage total
) {
}
