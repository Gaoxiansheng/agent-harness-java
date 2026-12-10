package com.agentharness.trigger.http.command;

import com.agentharness.api.dto.SessionRestoreResponseDTO;
import com.agentharness.api.response.Response;
import com.agentharness.cases.session.ISessionRestoreCase;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/harness/sessions")
public class HarnessSessionCommandController {

    private final ISessionRestoreCase sessionRestoreCase;

    public HarnessSessionCommandController(ISessionRestoreCase sessionRestoreCase) {
        this.sessionRestoreCase = sessionRestoreCase;
    }

    @PostMapping("/{sessionId}/restore")
    public Response<SessionRestoreResponseDTO> restore(@PathVariable("sessionId") String sessionId) {
        return Response.success(sessionRestoreCase.execute(new com.agentharness.api.dto.SessionRestoreRequestDTO(sessionId)));
    }
}
