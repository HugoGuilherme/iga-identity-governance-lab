package com.hugo.igalab.access.assignment.entity;

import com.hugo.igalab.access.assignment.enums.AccessAssignmentStatus;
import com.hugo.igalab.access.role.entity.BusinessRole;
import com.hugo.igalab.identity.entity.Identity;
import com.hugo.igalab.shared.exception.BusinessException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "access_assignments")
public class AccessAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "identity_id", nullable = false)
    private Identity identity;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "business_role_id", nullable = false)
    private BusinessRole businessRole;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccessAssignmentStatus status;

    @Column(nullable = false)
    private String assignedBy;

    @Column(nullable = false, updatable = false)
    private Instant assignedAt;

    private String revokedBy;

    private Instant revokedAt;

    protected AccessAssignment() {
    }

    public AccessAssignment(Identity identity, BusinessRole businessRole, String assignedBy) {
        this.identity = identity;
        this.businessRole = businessRole;
        this.assignedBy = assignedBy;
        this.assignedAt = Instant.now();
        this.status = AccessAssignmentStatus.ACTIVE;
    }

    public void revoke(String revokedBy) {
        if (this.status == AccessAssignmentStatus.REVOKED) {
            throw new BusinessException("Access assignment is already revoked");
        }

        this.status = AccessAssignmentStatus.REVOKED;
        this.revokedBy = revokedBy;
        this.revokedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public Identity getIdentity() {
        return identity;
    }

    public BusinessRole getBusinessRole() {
        return businessRole;
    }

    public AccessAssignmentStatus getStatus() {
        return status;
    }

    public String getAssignedBy() {
        return assignedBy;
    }

    public Instant getAssignedAt() {
        return assignedAt;
    }

    public String getRevokedBy() {
        return revokedBy;
    }

    public Instant getRevokedAt() {
        return revokedAt;
    }
}
