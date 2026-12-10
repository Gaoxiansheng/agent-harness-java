package com.agentharness.infrastructure.dao.po;

import java.time.Instant;

/**
 * 保存一条分层插件配置。
 *
 * @author gaojinxin
 */
public record HarnessPluginConfigPO(
        String pluginId,
        String configKey,
        String configValue,
        String configLayer,
        Instant updatedAt
) {
}
