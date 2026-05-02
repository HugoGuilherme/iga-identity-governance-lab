package com.hugo.igalab.identity.mapper;

import org.springframework.stereotype.Component;

import com.hugo.igalab.identity.dto.CreateJoinerRequest;
import com.hugo.igalab.identity.dto.IdentityResponse;
import com.hugo.igalab.identity.entity.Identity;

@Component
public class IdentityMapper {

    public Identity toEntity(CreateJoinerRequest request) {
        return new Identity(
                request.fullName(),
                request.email(),
                request.username(),
                request.department(),
                request.jobTitle(),
                request.managerUsername()
        );
    }

    public IdentityResponse toResponse(Identity identity) {
        return new IdentityResponse(
                identity.getId(),
                identity.getFullName(),
                identity.getEmail(),
                identity.getUsername(),
                identity.getDepartment(),
                identity.getJobTitle(),
                identity.getManagerUsername(),
                identity.getStatus(),
                identity.getCreatedAt(),
                identity.getUpdatedAt()
        );
    }
}