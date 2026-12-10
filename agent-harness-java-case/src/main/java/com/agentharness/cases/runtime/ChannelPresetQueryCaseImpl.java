package com.agentharness.cases.runtime;

import com.agentharness.api.dto.ChannelPresetResponseDTO;
import com.agentharness.cases.runtime.factory.ChannelPipelineFactory;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 渠道模板查询用例实现。
 * <p>流程：将查询交给渠道 Pipeline → 执行模板列表节点 → 返回 DTO 列表。</p>
 *
 * @author gaojinxin
 */
@Service
public class ChannelPresetQueryCaseImpl implements IChannelPresetQueryCase {

    private final ChannelPipelineFactory channelPipelineFactory;

    public ChannelPresetQueryCaseImpl(ChannelPipelineFactory channelPipelineFactory) {
        this.channelPipelineFactory = channelPipelineFactory;
    }

    /**
     * 编排渠道模板查询，执行查询 Pipeline 并返回 DTO 列表。
     */
    @Override
    public List<ChannelPresetResponseDTO> listPresets() {
        return channelPipelineFactory.listPresetsPipeline().execute(null);
    }
}
