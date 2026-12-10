package com.agentharness.domain.skill.model.entity;

import com.agentharness.domain.skill.model.valobj.SkillInvocationPolicy;
import com.agentharness.domain.skill.model.valobj.SkillSource;
import java.util.Optional;

/**
 * SkillCandidate 表示SkillCandidate。
 */
public record SkillCandidate(
        String name,
        String description,
        Optional<String> whenToUse,
        SkillInvocationPolicy invocation,
        SkillSource source,
        String provider,
        Optional<String> path,
        int rank,
        String locator
) {}
