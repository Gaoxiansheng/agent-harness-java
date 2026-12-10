package com.agentharness.cases.runtime.factory;

import com.agentharness.cases.orchestration.CasePipeline;
import com.agentharness.cases.orchestration.CasePipelineFactory;
import com.agentharness.cases.orchestration.NoContext;
import com.agentharness.api.dto.ChannelPresetResponseDTO;
import com.agentharness.api.dto.DiscoverModelsRequestDTO;
import com.agentharness.cases.runtime.node.ChannelPresetListNode;
import com.agentharness.cases.runtime.node.ModelDiscoverySyncNode;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 渠道 Pipeline 工厂。
 * <p>流程：按查询目标组装 Pipeline，分别路由到渠道模板列表节点和上游模型同步节点。</p>
 * <p>数据示例：模板列表无入参返回全部渠道模板；模型同步传入 baseUrl/protocol 返回模型编码列表。</p>
 *
 * @author gaojinxin
 */
@Service
public class ChannelPipelineFactory
        implements CasePipelineFactory<Void, NoContext, List<ChannelPresetResponseDTO>> {

    private final ChannelPresetListNode channelPresetListNode;
    private final ModelDiscoverySyncNode modelDiscoverySyncNode;

    public ChannelPipelineFactory(
            ChannelPresetListNode channelPresetListNode,
            ModelDiscoverySyncNode modelDiscoverySyncNode
    ) {
        this.channelPresetListNode = channelPresetListNode;
        this.modelDiscoverySyncNode = modelDiscoverySyncNode;
    }

    /**
     * 构建渠道模板列表 Pipeline。
     */
    public CasePipeline<Void, NoContext, List<ChannelPresetResponseDTO>> listPresetsPipeline() {
        return CasePipeline.of("List channel presets", channelPresetListNode, () -> NoContext.INSTANCE);
    }

    /**
     * 构建上游模型同步 Pipeline。
     */
    public CasePipeline<DiscoverModelsRequestDTO, NoContext, List<String>> syncModelsPipeline() {
        return CasePipeline.of("Sync upstream models", modelDiscoverySyncNode, () -> NoContext.INSTANCE);
    }

    /**
     * 构建默认执行 Pipeline，绑定渠道模板列表节点。
     */
    @Override
    public CasePipeline<Void, NoContext, List<ChannelPresetResponseDTO>> pipeline() {
        return listPresetsPipeline();
    }
}
