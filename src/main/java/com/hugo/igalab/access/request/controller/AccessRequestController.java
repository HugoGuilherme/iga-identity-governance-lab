package com.hugo.igalab.access.request.controller;

import com.hugo.igalab.access.request.dto.AccessRequestResponse;
import com.hugo.igalab.access.request.dto.CreateAccessRequestRequest;
import com.hugo.igalab.access.request.dto.DecideAccessRequestRequest;
import com.hugo.igalab.access.request.service.AccessRequestService;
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
@RequestMapping("/api/access-requests")
public class AccessRequestController {

    private final AccessRequestService accessRequestService;

    public AccessRequestController(AccessRequestService accessRequestService) {
        this.accessRequestService = accessRequestService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccessRequestResponse create(@Valid @RequestBody CreateAccessRequestRequest request) {
        return accessRequestService.create(request);
    }

    @PostMapping("/{id}/approve")
    public AccessRequestResponse approve(
            @PathVariable Long id,
            @Valid @RequestBody DecideAccessRequestRequest request
    ) {
        return accessRequestService.approve(id, request);
    }

    @PostMapping("/{id}/reject")
    public AccessRequestResponse reject(
            @PathVariable Long id,
            @Valid @RequestBody DecideAccessRequestRequest request
    ) {
        return accessRequestService.reject(id, request);
    }

    @GetMapping
    public List<AccessRequestResponse> findAll() {
        return accessRequestService.findAll();
    }
}
