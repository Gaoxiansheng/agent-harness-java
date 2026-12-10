package com.agentharness.api;

import com.agentharness.api.dto.CreateWorkspaceRequestDTO;
import com.agentharness.api.dto.RenameWorkspaceRequestDTO;
import com.agentharness.api.dto.ReorderWorkspaceRequestDTO;
import com.agentharness.api.dto.WorkspaceEntryResponseDTO;
import com.agentharness.api.response.Response;
import java.util.List;

public interface IWorkspaceCommandApi {

    Response<List<WorkspaceEntryResponseDTO>> createWorkspace(CreateWorkspaceRequestDTO request);

    Response<List<WorkspaceEntryResponseDTO>> deleteWorkspace(String name);

    Response<List<WorkspaceEntryResponseDTO>> renameWorkspace(String name, RenameWorkspaceRequestDTO request);

    Response<List<WorkspaceEntryResponseDTO>> reorderWorkspaces(ReorderWorkspaceRequestDTO request);
}
