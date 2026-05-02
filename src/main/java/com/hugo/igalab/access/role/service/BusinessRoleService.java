package com.hugo.igalab.access.role.service;

import com.hugo.igalab.access.role.dto.BusinessRoleResponse;
import com.hugo.igalab.access.role.dto.CreateBusinessRoleRequest;
import com.hugo.igalab.access.role.entity.BusinessRole;
import com.hugo.igalab.access.role.mapper.BusinessRoleMapper;
import com.hugo.igalab.access.role.repository.BusinessRoleRepository;
import com.hugo.igalab.audit.entity.AuditAction;
import com.hugo.igalab.audit.service.AuditService;
import com.hugo.igalab.shared.exception.BusinessException;
import com.hugo.igalab.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BusinessRoleService {

    private final BusinessRoleRepository businessRoleRepository;
    private final BusinessRoleMapper businessRoleMapper;
    private final AuditService auditService;

    public BusinessRoleService(
            BusinessRoleRepository businessRoleRepository,
            BusinessRoleMapper businessRoleMapper,
            AuditService auditService
    ) {
        this.businessRoleRepository = businessRoleRepository;
        this.businessRoleMapper = businessRoleMapper;
        this.auditService = auditService;
    }

    @Transactional
    public BusinessRoleResponse create(CreateBusinessRoleRequest request) {
        if (businessRoleRepository.existsByName(request.name())) {
            throw new BusinessException("Business role already exists: " + request.name());
        }

        BusinessRole savedRole = businessRoleRepository.save(
                new BusinessRole(request.name(), request.description())
        );

        auditService.record(
                AuditAction.BUSINESS_ROLE_CREATED,
                request.actorUsername(),
                "BusinessRole",
                savedRole.getId(),
                savedRole.getName(),
                "Business role created"
        );

        return businessRoleMapper.toResponse(savedRole);
    }

    @Transactional(readOnly = true)
    public List<BusinessRoleResponse> findAll() {
        return businessRoleRepository.findAll()
                .stream()
                .map(businessRoleMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public BusinessRole findEntityById(Long id) {
        return businessRoleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Business role not found with id: " + id));
    }
}
