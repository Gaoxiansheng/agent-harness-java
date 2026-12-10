package com.agentharness.infrastructure.adapter.llm.openai;

import com.agentharness.domain.llm.adapter.ResolvedRetryPolicy;
import java.util.List;

/**
 * {@link OpenAiStreamAdapter} 的配置项。
 * <p>
 * 对应 TS 侧 {@code OpenAiStreamAdapterOptions} 和 {@code OpenAiStreamAdapterOptions}。
 *
 * <p>调用流程：模型请求 → HTTP 客户端 → 解析 JSON/SSE → 归一化为领域事件。</p>
 * <p>示例：上游返回 token delta 时，适配器转换为 LLM 增量事件。</p>
 * @author gaojinxin
 */
public record OpenAiStreamAdapterOptions(
        String baseUrl,
        String apiKey,
        int maxTokens,
        int defaultContextWindow,
        int streamIdleTimeoutMs,
        List<CatalogModel> models,
        ResolvedRetryPolicy retryPolicy
) {
    public OpenAiStreamAdapterOptions {
        java.util.Objects.requireNonNull(baseUrl, "baseUrl");
        java.util.Objects.requireNonNull(apiKey, "apiKey");
        models = List.copyOf(models);
    }

    /**
     * 解析e Api Key。
     */
    public String resolveApiKey() {
        return apiKey;
    }
}
