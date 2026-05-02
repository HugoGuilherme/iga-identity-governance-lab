package com.hugo.igalab.identity.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hugo.igalab.access.assignment.service.AccessAssignmentService;
import com.hugo.igalab.audit.entity.AuditAction;
import com.hugo.igalab.audit.service.AuditService;
import com.hugo.igalab.identity.dto.ApproveJoinerRequest;
import com.hugo.igalab.identity.dto.CreateJoinerRequest;
import com.hugo.igalab.identity.dto.IdentityResponse;
import com.hugo.igalab.identity.dto.LeaverRequest;
import com.hugo.igalab.identity.dto.MoveIdentityRequest;
import com.hugo.igalab.identity.entity.Identity;
import com.hugo.igalab.identity.mapper.IdentityMapper;
import com.hugo.igalab.identity.repository.IdentityRepository;
import com.hugo.igalab.shared.exception.BusinessException;
import com.hugo.igalab.shared.exception.ResourceNotFoundException;

@Service
public class IdentityService {

    private final IdentityRepository identityRepository;
    private final IdentityMapper identityMapper;
    private final AuditService auditService;
    private final AccessAssignmentService accessAssignmentService;

    public IdentityService(
            IdentityRepository identityRepository,
            IdentityMapper identityMapper,
            AuditService auditService,
            AccessAssignmentService accessAssignmentService
    ) {
        this.identityRepository = identityRepository;
        this.identityMapper = identityMapper;
        this.auditService = auditService;
        this.accessAssignmentService = accessAssignmentService;
    }

    @Transactional
    public IdentityResponse createJoiner(CreateJoinerRequest request) {
        validateUniqueIdentity(request);

        Identity identity = identityMapper.toEntity(request);
        Identity savedIdentity = identityRepository.save(identity);

        auditService.record(
                AuditAction.IDENTITY_JOINER_CREATED,
                "system",
                "Identity",
                savedIdentity.getId(),
                savedIdentity.getUsername(),
                "Joiner identity created with status PENDING"
        );

        return identityMapper.toResponse(savedIdentity);
    }

    @Transactional(readOnly = true)
    public List<IdentityResponse> findAll() {
        return identityRepository.findAll()
                .stream()
                .map(identityMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public IdentityResponse findById(Long id) {
        Identity identity = identityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Identity not found with id: " + id));

        return identityMapper.toResponse(identity);
    }

    @Transactional
    public IdentityResponse approveJoiner(Long id, ApproveJoinerRequest request) {
        Identity identity = identityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Identity not found with id: " + id));

        identity.approveJoiner();

        Identity savedIdentity = identityRepository.save(identity);

        auditService.record(
                AuditAction.IDENTITY_JOINER_APPROVED,
                request.approverUsername(),
                "Identity",
                savedIdentity.getId(),
                savedIdentity.getUsername(),
                "Joiner approved and identity activated. Comment: " + request.comment()
        );

        return identityMapper.toResponse(savedIdentity);
    }

    @Transactional
    public IdentityResponse move(Long id, MoveIdentityRequest request) {
        Identity identity = identityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Identity not found with id: " + id));

        String oldDepartment = identity.getDepartment();
        String oldJobTitle = identity.getJobTitle();
        String oldManagerUsername = identity.getManagerUsername();

        identity.move(request.department(), request.jobTitle(), request.managerUsername());

        Identity savedIdentity = identityRepository.save(identity);

        auditService.record(
                AuditAction.IDENTITY_MOVED,
                request.actorUsername(),
                "Identity",
                savedIdentity.getId(),
                savedIdentity.getUsername(),
                "Identity moved from " + oldDepartment + "/" + oldJobTitle + "/" + oldManagerUsername
                        + " to " + savedIdentity.getDepartment() + "/" + savedIdentity.getJobTitle()
                        + "/" + savedIdentity.getManagerUsername() + ". Comment: " + normalizeComment(request.comment())
        );

        return identityMapper.toResponse(savedIdentity);
    }

    @Transactional
    public IdentityResponse leaver(Long id, LeaverRequest request) {
        Identity identity = identityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Identity not found with id: " + id));

        identity.terminate();

        Identity savedIdentity = identityRepository.save(identity);
        int revokedAccessCount = accessAssignmentService.revokeActiveAssignmentsForLeaver(
                savedIdentity.getId(),
                request.actorUsername()
        );

        auditService.record(
                AuditAction.IDENTITY_LEAVER_PROCESSED,
                request.actorUsername(),
                "Identity",
                savedIdentity.getId(),
                savedIdentity.getUsername(),
                "Leaver processed and identity terminated. Revoked accesses: " + revokedAccessCount
                        + ". Comment: " + normalizeComment(request.comment())
        );

        return identityMapper.toResponse(savedIdentity);
    }

    private void validateUniqueIdentity(CreateJoinerRequest request) {
        if (identityRepository.existsByEmail(request.email())) {
            throw new BusinessException("Email already exists: " + request.email());
        }

        if (identityRepository.existsByUsername(request.username())) {
            throw new BusinessException("Username already exists: " + request.username());
        }
    }

    private String normalizeComment(String comment) {
        return comment == null || comment.isBlank() ? "N/A" : comment;
    }
}
