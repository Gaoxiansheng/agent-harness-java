package com.agentharness.domain.skill.model.entity;

import com.agentharness.domain.skill.model.valobj.SkillInvocationPolicy;
import com.agentharness.domain.skill.model.valobj.SkillSource;
import java.util.Optional;

/**
 * SkillDefinition 表示SkillDefinition。
 */
public record SkillDefinition(
        String name,
        String description,
        Optional<String> whenToUse,
        SkillInvocationPolicy invocation,
        SkillSource source,
        String provider,
        String content,
        Optional<String> path
) {}
