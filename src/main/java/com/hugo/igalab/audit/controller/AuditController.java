package com.hugo.igalab.audit.controller;

import com.hugo.igalab.audit.dto.AuditEventResponse;
import com.hugo.igalab.audit.service.AuditService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @GetMapping("/api/audit-events")
    public List<AuditEventResponse> findAll() {
        return auditService.findAll();
    }
}
