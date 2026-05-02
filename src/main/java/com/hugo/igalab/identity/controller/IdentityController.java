package com.hugo.igalab.identity.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.hugo.igalab.identity.dto.ApproveJoinerRequest;
import com.hugo.igalab.identity.dto.CreateJoinerRequest;
import com.hugo.igalab.identity.dto.IdentityResponse;
import com.hugo.igalab.identity.dto.LeaverRequest;
import com.hugo.igalab.identity.dto.MoveIdentityRequest;
import com.hugo.igalab.identity.service.IdentityService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/identities")
public class IdentityController {

    private final IdentityService identityService;

    public IdentityController(IdentityService identityService) {
        this.identityService = identityService;
    }

    @GetMapping
    public List<IdentityResponse> findAll() {
        return identityService.findAll();
    }

    @GetMapping("/{id}")
    public IdentityResponse findById(@PathVariable Long id) {
        return identityService.findById(id);
    }

    @PostMapping("/joiner")
    @ResponseStatus(HttpStatus.CREATED)
    public IdentityResponse createJoiner(@Valid @RequestBody CreateJoinerRequest request) {
        return identityService.createJoiner(request);
    }

    @PostMapping("/{id}/approve-joiner")
    public IdentityResponse approveJoiner(
            @PathVariable Long id,
            @Valid @RequestBody ApproveJoinerRequest request
    ) {
        return identityService.approveJoiner(id, request);
    }

    @PostMapping("/{id}/move")
    public IdentityResponse move(
            @PathVariable Long id,
            @Valid @RequestBody MoveIdentityRequest request
    ) {
        return identityService.move(id, request);
    }

    @PostMapping("/{id}/leaver")
    public IdentityResponse leaver(
            @PathVariable Long id,
            @Valid @RequestBody LeaverRequest request
    ) {
        return identityService.leaver(id, request);
    }
}
