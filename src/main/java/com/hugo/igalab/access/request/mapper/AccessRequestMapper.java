package com.hugo.igalab.access.request.mapper;

import com.hugo.igalab.access.request.dto.AccessRequestResponse;
import com.hugo.igalab.access.request.entity.AccessRequest;
import org.springframework.stereotype.Component;

@Component
public class AccessRequestMapper {

    public AccessRequestResponse toResponse(AccessRequest accessRequest) {
        return new AccessRequestResponse(
                accessRequest.getId(),
                accessRequest.getIdentity().getId(),
                accessRequest.getIdentity().getUsername(),
                accessRequest.getBusinessRole().getId(),
                accessRequest.getBusinessRole().getName(),
                accessRequest.getRequesterUsername(),
                accessRequest.getJustification(),
                accessRequest.getStatus(),
                accessRequest.getApproverUsername(),
                accessRequest.getDecisionComment(),
                accessRequest.getCreatedAt(),
                accessRequest.getDecidedAt()
        );
    }
}
