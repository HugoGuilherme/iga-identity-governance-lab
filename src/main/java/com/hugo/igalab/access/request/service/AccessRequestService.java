package com.hugo.igalab.access.request.service;

import com.hugo.igalab.access.assignment.enums.AccessAssignmentStatus;
import com.hugo.igalab.access.assignment.repository.AccessAssignmentRepository;
import com.hugo.igalab.access.assignment.service.AccessAssignmentService;
import com.hugo.igalab.access.request.dto.AccessRequestResponse;
import com.hugo.igalab.access.request.dto.CreateAccessRequestRequest;
import com.hugo.igalab.access.request.dto.DecideAccessRequestRequest;
import com.hugo.igalab.access.request.entity.AccessRequest;
import com.hugo.igalab.access.request.mapper.AccessRequestMapper;
import com.hugo.igalab.access.request.repository.AccessRequestRepository;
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
public class AccessRequestService {

    private final AccessRequestRepository accessRequestRepository;
    private final IdentityRepository identityRepository;
    private final BusinessRoleService businessRoleService;
    private final AccessAssignmentRepository accessAssignmentRepository;
    private final AccessAssignmentService accessAssignmentService;
    private final AccessRequestMapper accessRequestMapper;
    private final AuditService auditService;

    public AccessRequestService(
            AccessRequestRepository accessRequestRepository,
            IdentityRepository identityRepository,
            BusinessRoleService businessRoleService,
            AccessAssignmentRepository accessAssignmentRepository,
            AccessAssignmentService accessAssignmentService,
            AccessRequestMapper accessRequestMapper,
            AuditService auditService
    ) {
        this.accessRequestRepository = accessRequestRepository;
        this.identityRepository = identityRepository;
        this.businessRoleService = businessRoleService;
        this.accessAssignmentRepository = accessAssignmentRepository;
        this.accessAssignmentService = accessAssignmentService;
        this.accessRequestMapper = accessRequestMapper;
        this.auditService = auditService;
    }

    @Transactional
    public AccessRequestResponse create(CreateAccessRequestRequest request) {
        Identity identity = findIdentity(request.identityId());
        BusinessRole businessRole = businessRoleService.findEntityById(request.businessRoleId());

        validateRequestable(identity, businessRole);

        AccessRequest savedRequest = accessRequestRepository.save(
                new AccessRequest(
                        identity,
                        businessRole,
                        request.requesterUsername(),
                        request.justification()
                )
        );

        auditService.record(
                AuditAction.ACCESS_REQUEST_CREATED,
                request.requesterUsername(),
                "Identity",
                identity.getId(),
                identity.getUsername(),
                "Access requested: " + businessRole.getName()
        );

        return accessRequestMapper.toResponse(savedRequest);
    }

    @Transactional
    public AccessRequestResponse approve(Long id, DecideAccessRequestRequest request) {
        AccessRequest accessRequest = findAccessRequest(id);

        accessRequest.approve(request.approverUsername(), normalizeComment(request.decisionComment()));

        AccessRequest savedRequest = accessRequestRepository.save(accessRequest);

        accessAssignmentService.assignAccess(
                savedRequest.getIdentity().getId(),
                savedRequest.getBusinessRole().getId(),
                request.approverUsername()
        );

        auditService.record(
                AuditAction.ACCESS_REQUEST_APPROVED,
                request.approverUsername(),
                "Identity",
                savedRequest.getIdentity().getId(),
                savedRequest.getIdentity().getUsername(),
                "Access request approved: " + savedRequest.getBusinessRole().getName()
                        + ". Comment: " + normalizeComment(request.decisionComment())
        );

        return accessRequestMapper.toResponse(savedRequest);
    }

    @Transactional
    public AccessRequestResponse reject(Long id, DecideAccessRequestRequest request) {
        AccessRequest accessRequest = findAccessRequest(id);

        accessRequest.reject(request.approverUsername(), normalizeComment(request.decisionComment()));

        AccessRequest savedRequest = accessRequestRepository.save(accessRequest);

        auditService.record(
                AuditAction.ACCESS_REQUEST_REJECTED,
                request.approverUsername(),
                "Identity",
                savedRequest.getIdentity().getId(),
                savedRequest.getIdentity().getUsername(),
                "Access request rejected: " + savedRequest.getBusinessRole().getName()
                        + ". Comment: " + normalizeComment(request.decisionComment())
        );

        return accessRequestMapper.toResponse(savedRequest);
    }

    @Transactional(readOnly = true)
    public List<AccessRequestResponse> findAll() {
        return accessRequestRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(accessRequestMapper::toResponse)
                .toList();
    }

    private Identity findIdentity(Long identityId) {
        return identityRepository.findById(identityId)
                .orElseThrow(() -> new ResourceNotFoundException("Identity not found with id: " + identityId));
    }

    private AccessRequest findAccessRequest(Long id) {
        return accessRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Access request not found with id: " + id));
    }

    private void validateRequestable(Identity identity, BusinessRole businessRole) {
        if (identity.getStatus() != IdentityStatus.ACTIVE) {
            throw new BusinessException("Only active identities can request access");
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

    private String normalizeComment(String comment) {
        return comment == null || comment.isBlank() ? "N/A" : comment;
    }
}
