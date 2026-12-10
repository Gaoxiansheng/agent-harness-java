package com.agentharness.infrastructure.adapter.llm.openai;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * 通用 OpenAI 兼容适配器，继承流式协议实现，可接入任意兼容端点
 * （OpenAI、Ollama、Groq、Together 等）。仅覆盖 provider 标识，请求与响应格式一致。
 *
 * @author gaojinxin
 */
public class OpenAiCompatibleAdapter extends OpenAiStreamAdapter {

    private final String providerId;

    /**
     * 打开 Ai Compatible Adapter。
     * 流程：适配外部协议或资源 → 调用底层能力 → 返回结果。
     * @param providerId 模型提供方 ID参数。
     * @param options Agent 配置。
     * @param objectMapper object Mapper参数。
     * @return 方法执行结果。
     */
    public OpenAiCompatibleAdapter(String providerId, OpenAiStreamAdapterOptions options, ObjectMapper objectMapper) {
        super(options, objectMapper);
        this.providerId = providerId;
    }

    @Override
    public String providerId() {
        return providerId;
    }

    @Override
    public LlmProviderInfo providerInfo(String provider) {
        return new LlmProviderInfo(provider, capitalize(provider));
    }

    /**
     * 处理capitalize。
     * 流程：适配外部协议或资源 → 调用底层能力 → 返回结果。
     * @param s s参数。
     * @return 方法执行结果。
     */
    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
