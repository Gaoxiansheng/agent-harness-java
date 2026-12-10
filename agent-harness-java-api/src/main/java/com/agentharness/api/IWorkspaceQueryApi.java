package com.agentharness.api;

import com.agentharness.api.dto.WorkspaceEntryResponseDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface IWorkspaceQueryApi {

    Response<List<WorkspaceEntryResponseDTO>> getWorkspaces();

    Response<List<String>> listDirectories(String path);
}
