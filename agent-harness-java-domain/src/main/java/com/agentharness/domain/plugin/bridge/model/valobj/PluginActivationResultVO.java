package com.agentharness.domain.plugin.bridge.model.valobj;

import com.agentharness.domain.plugin.registry.model.valobj.PluginInstallStatusEnumVO;
import java.time.Instant;

/**
 * Returns the result of activating one installed plugin.
 *
 * <p>调用流程：插件安装/激活 → Bridge 转换 → Runtime 执行 → Hook/事件回传。</p>
 * <p>示例：Java SPI 插件注册工具后，Agent 可通过工具名调用其 run 方法。</p>
 * @author gaojinxin
 */
public record PluginActivationResultVO(
        String pluginId,
        PluginInstallStatusEnumVO status,
        PluginPackageTypeEnumVO packageType,
        String runtimeCommand,
        boolean bridgeReady,
        String message,
        Instant checkedAt
) {
}
