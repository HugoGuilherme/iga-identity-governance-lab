package com.hugo.igalab.audit.service;

import com.hugo.igalab.audit.dto.AuditEventResponse;
import com.hugo.igalab.audit.entity.AuditAction;
import com.hugo.igalab.audit.entity.AuditEvent;
import com.hugo.igalab.audit.mapper.AuditEventMapper;
import com.hugo.igalab.audit.repository.AuditEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuditService {

    private final AuditEventRepository auditEventRepository;
    private final AuditEventMapper auditEventMapper;

    public AuditService(
            AuditEventRepository auditEventRepository,
            AuditEventMapper auditEventMapper
    ) {
        this.auditEventRepository = auditEventRepository;
        this.auditEventMapper = auditEventMapper;
    }

    @Transactional
    public void record(
            AuditAction action,
            String actorUsername,
            String targetType,
            Long targetId,
            String targetUsername,
            String description
    ) {
        AuditEvent auditEvent = new AuditEvent(
                action,
                actorUsername,
                targetType,
                targetId,
                targetUsername,
                description
        );

        auditEventRepository.save(auditEvent);
    }

    @Transactional(readOnly = true)
    public List<AuditEventResponse> findAll() {
        return auditEventRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(auditEventMapper::toResponse)
                .toList();
    }
}
