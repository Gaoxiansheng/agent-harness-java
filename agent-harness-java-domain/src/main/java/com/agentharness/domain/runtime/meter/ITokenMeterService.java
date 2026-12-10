package com.agentharness.domain.runtime.meter;

import com.agentharness.domain.runtime.meter.model.valobj.TokenUsageSummaryVO;

public interface ITokenMeterService {

    TokenUsageSummaryVO summarize(String sessionId);
}
