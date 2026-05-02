package com.hugo.igalab.access.assignment.mapper;

import com.hugo.igalab.access.assignment.dto.AccessAssignmentResponse;
import com.hugo.igalab.access.assignment.entity.AccessAssignment;
import org.springframework.stereotype.Component;

@Component
public class AccessAssignmentMapper {

    public AccessAssignmentResponse toResponse(AccessAssignment assignment) {
        return new AccessAssignmentResponse(
                assignment.getId(),
                assignment.getIdentity().getId(),
                assignment.getIdentity().getUsername(),
                assignment.getBusinessRole().getId(),
                assignment.getBusinessRole().getName(),
                assignment.getStatus(),
                assignment.getAssignedBy(),
                assignment.getAssignedAt(),
                assignment.getRevokedBy(),
                assignment.getRevokedAt()
        );
    }
}
