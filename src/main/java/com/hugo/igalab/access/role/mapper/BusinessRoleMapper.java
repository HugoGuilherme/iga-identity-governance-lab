package com.hugo.igalab.access.role.mapper;

import com.hugo.igalab.access.role.dto.BusinessRoleResponse;
import com.hugo.igalab.access.role.entity.BusinessRole;
import org.springframework.stereotype.Component;

@Component
public class BusinessRoleMapper {

    public BusinessRoleResponse toResponse(BusinessRole role) {
        return new BusinessRoleResponse(
                role.getId(),
                role.getName(),
                role.getDescription(),
                role.isActive(),
                role.getCreatedAt(),
                role.getUpdatedAt()
        );
    }
}
