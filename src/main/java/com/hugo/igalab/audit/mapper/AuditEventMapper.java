package com.hugo.igalab.audit.mapper;

import com.hugo.igalab.audit.dto.AuditEventResponse;
import com.hugo.igalab.audit.entity.AuditEvent;
import org.springframework.stereotype.Component;

@Component
public class AuditEventMapper {

    public AuditEventResponse toResponse(AuditEvent auditEvent) {
        return new AuditEventResponse(
                auditEvent.getId(),
                auditEvent.getAction(),
                auditEvent.getActorUsername(),
                auditEvent.getTargetType(),
                auditEvent.getTargetId(),
                auditEvent.getTargetUsername(),
                auditEvent.getDescription(),
                auditEvent.getCreatedAt()
        );
    }
}
