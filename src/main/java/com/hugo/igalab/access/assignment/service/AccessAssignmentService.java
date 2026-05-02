package com.hugo.igalab.access.assignment.service;

import com.hugo.igalab.access.assignment.dto.AccessAssignmentResponse;
import com.hugo.igalab.access.assignment.dto.CreateAccessAssignmentRequest;
import com.hugo.igalab.access.assignment.dto.RevokeAccessAssignmentRequest;
import com.hugo.igalab.access.assignment.entity.AccessAssignment;
import com.hugo.igalab.access.assignment.enums.AccessAssignmentStatus;
import com.hugo.igalab.access.assignment.mapper.AccessAssignmentMapper;
import com.hugo.igalab.access.assignment.repository.AccessAssignmentRepository;
import com.hugo.igalab.access.role.entity.BusinessRole;
import com.hugo.igalab.access.role.service.BusinessRoleService;
import com.hugo.igalab.audit.entity.AuditAction;
import com.hugo.igalab.audit.service.AuditService;
import com.hugo.igalab.identity.entity.Identity;
import com.hugo.igalab.identity.enums.IdentityStatus;
import com.hugo.igalab.identity.repository.IdentityRepository;
import com.hugo.igalab.shared.exception.BusinessException;
import com.hugo.igalab.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AccessAssignmentService {

    private final AccessAssignmentRepository accessAssignmentRepository;
    private final IdentityRepository identityRepository;
    private final BusinessRoleService businessRoleService;
    private final AccessAssignmentMapper accessAssignmentMapper;
    private final AuditService auditService;

    public AccessAssignmentService(
            AccessAssignmentRepository accessAssignmentRepository,
            IdentityRepository identityRepository,
            BusinessRoleService businessRoleService,
            AccessAssignmentMapper accessAssignmentMapper,
            AuditService auditService
    ) {
        this.accessAssignmentRepository = accessAssignmentRepository;
        this.identityRepository = identityRepository;
        this.businessRoleService = businessRoleService;
        this.accessAssignmentMapper = accessAssignmentMapper;
        this.auditService = auditService;
    }

    @Transactional
    public AccessAssignmentResponse assign(CreateAccessAssignmentRequest request) {
        AccessAssignment assignment = assignAccess(
                request.identityId(),
                request.businessRoleId(),
                request.assignedBy()
        );

        return accessAssignmentMapper.toResponse(assignment);
    }

    @Transactional
    public AccessAssignment assignAccess(Long identityId, Long businessRoleId, String assignedBy) {
        Identity identity = findIdentity(identityId);
        BusinessRole businessRole = businessRoleService.findEntityById(businessRoleId);

        validateAssignable(identity, businessRole);

        AccessAssignment savedAssignment = accessAssignmentRepository.save(
                new AccessAssignment(identity, businessRole, assignedBy)
        );

        auditService.record(
                AuditAction.ACCESS_ASSIGNED,
                assignedBy,
                "Identity",
                identity.getId(),
                identity.getUsername(),
                "Access assigned: " + businessRole.getName()
        );

        return savedAssignment;
    }

    @Transactional
    public AccessAssignmentResponse revoke(Long id, RevokeAccessAssignmentRequest request) {
        AccessAssignment assignment = accessAssignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Access assignment not found with id: " + id));

        assignment.revoke(request.revokedBy());

        AccessAssignment savedAssignment = accessAssignmentRepository.save(assignment);

        auditService.record(
                AuditAction.ACCESS_REVOKED,
                request.revokedBy(),
                "Identity",
                savedAssignment.getIdentity().getId(),
                savedAssignment.getIdentity().getUsername(),
                "Access revoked: " + savedAssignment.getBusinessRole().getName()
        );

        return accessAssignmentMapper.toResponse(savedAssignment);
    }

    @Transactional
    public int revokeActiveAssignmentsForLeaver(Long identityId, String revokedBy) {
        List<AccessAssignment> activeAssignments = accessAssignmentRepository.findAllByIdentityIdAndStatus(
                identityId,
                AccessAssignmentStatus.ACTIVE
        );

        activeAssignments.forEach(assignment -> {
            assignment.revoke(revokedBy);
            auditService.record(
                    AuditAction.ACCESS_REVOKED,
                    revokedBy,
                    "Identity",
                    assignment.getIdentity().getId(),
                    assignment.getIdentity().getUsername(),
                    "Access revoked by leaver process: " + assignment.getBusinessRole().getName()
            );
        });

        accessAssignmentRepository.saveAll(activeAssignments);

        return activeAssignments.size();
    }

    @Transactional(readOnly = true)
    public List<AccessAssignmentResponse> findAll() {
        return accessAssignmentRepository.findAllByOrderByAssignedAtDesc()
                .stream()
                .map(accessAssignmentMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AccessAssignmentResponse> findAllByIdentity(Long identityId) {
        if (!identityRepository.existsById(identityId)) {
            throw new ResourceNotFoundException("Identity not found with id: " + identityId);
        }

        return accessAssignmentRepository.findAllByIdentityIdOrderByAssignedAtDesc(identityId)
                .stream()
                .map(accessAssignmentMapper::toResponse)
                .toList();
    }

    private Identity findIdentity(Long identityId) {
        return identityRepository.findById(identityId)
                .orElseThrow(() -> new ResourceNotFoundException("Identity not found with id: " + identityId));
    }

    private void validateAssignable(Identity identity, BusinessRole businessRole) {
        if (identity.getStatus() != IdentityStatus.ACTIVE) {
            throw new BusinessException("Only active identities can receive access");
        }

        if (!businessRole.isActive()) {
            throw new BusinessException("Business role is not active: " + businessRole.getName());
        }

        boolean alreadyAssigned = accessAssignmentRepository.existsByIdentityIdAndBusinessRoleIdAndStatus(
                identity.getId(),
                businessRole.getId(),
                AccessAssignmentStatus.ACTIVE
        );

        if (alreadyAssigned) {
            throw new BusinessException("Identity already has active access: " + businessRole.getName());
        }
    }
}
