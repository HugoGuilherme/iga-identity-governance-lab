package com.hugo.igalab.access.assignment.controller;

import com.hugo.igalab.access.assignment.dto.AccessAssignmentResponse;
import com.hugo.igalab.access.assignment.dto.CreateAccessAssignmentRequest;
import com.hugo.igalab.access.assignment.dto.RevokeAccessAssignmentRequest;
import com.hugo.igalab.access.assignment.service.AccessAssignmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AccessAssignmentController {

    private final AccessAssignmentService accessAssignmentService;

    public AccessAssignmentController(AccessAssignmentService accessAssignmentService) {
        this.accessAssignmentService = accessAssignmentService;
    }

    @PostMapping("/access-assignments")
    @ResponseStatus(HttpStatus.CREATED)
    public AccessAssignmentResponse assign(@Valid @RequestBody CreateAccessAssignmentRequest request) {
        return accessAssignmentService.assign(request);
    }

    @GetMapping("/access-assignments")
    public List<AccessAssignmentResponse> findAll() {
        return accessAssignmentService.findAll();
    }

    @PostMapping("/access-assignments/{id}/revoke")
    public AccessAssignmentResponse revoke(
            @PathVariable Long id,
            @Valid @RequestBody RevokeAccessAssignmentRequest request
    ) {
        return accessAssignmentService.revoke(id, request);
    }

    @GetMapping("/identities/{identityId}/access-assignments")
    public List<AccessAssignmentResponse> findAllByIdentity(@PathVariable Long identityId) {
        return accessAssignmentService.findAllByIdentity(identityId);
    }
}
