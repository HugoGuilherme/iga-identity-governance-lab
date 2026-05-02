package com.hugo.igalab.access.assignment.repository;

import com.hugo.igalab.access.assignment.entity.AccessAssignment;
import com.hugo.igalab.access.assignment.enums.AccessAssignmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccessAssignmentRepository extends JpaRepository<AccessAssignment, Long> {

    boolean existsByIdentityIdAndBusinessRoleIdAndStatus(
            Long identityId,
            Long businessRoleId,
            AccessAssignmentStatus status
    );

    List<AccessAssignment> findAllByOrderByAssignedAtDesc();

    List<AccessAssignment> findAllByIdentityIdOrderByAssignedAtDesc(Long identityId);

    List<AccessAssignment> findAllByIdentityIdAndStatus(Long identityId, AccessAssignmentStatus status);
}
