package com.agentharness.cases.plugin.analysis;

import com.agentharness.api.dto.PluginArtifactCandidateDTO;
import java.nio.file.Path;
import java.util.List;

public interface IPluginArtifactAnalyzer {

    PluginArtifactCandidateDTO analyzeJar(Path jarPath);

    List<PluginArtifactCandidateDTO> analyzeMavenDependency(String pomXml);
}
