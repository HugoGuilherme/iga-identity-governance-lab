package com.hugo.igalab.access.request.entity;

import com.hugo.igalab.access.request.enums.AccessRequestStatus;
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
@Table(name = "access_requests")
public class AccessRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "identity_id", nullable = false)
    private Identity identity;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "business_role_id", nullable = false)
    private BusinessRole businessRole;

    @Column(nullable = false)
    private String requesterUsername;

    @Column(nullable = false)
    private String justification;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccessRequestStatus status;

    private String approverUsername;

    private String decisionComment;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant decidedAt;

    protected AccessRequest() {
    }

    public AccessRequest(
            Identity identity,
            BusinessRole businessRole,
            String requesterUsername,
            String justification
    ) {
        this.identity = identity;
        this.businessRole = businessRole;
        this.requesterUsername = requesterUsername;
        this.justification = justification;
        this.status = AccessRequestStatus.PENDING;
        this.createdAt = Instant.now();
    }

    public void approve(String approverUsername, String decisionComment) {
        validatePending();
        this.status = AccessRequestStatus.APPROVED;
        this.approverUsername = approverUsername;
        this.decisionComment = decisionComment;
        this.decidedAt = Instant.now();
    }

    public void reject(String approverUsername, String decisionComment) {
        validatePending();
        this.status = AccessRequestStatus.REJECTED;
        this.approverUsername = approverUsername;
        this.decisionComment = decisionComment;
        this.decidedAt = Instant.now();
    }

    private void validatePending() {
        if (this.status != AccessRequestStatus.PENDING) {
            throw new BusinessException("Only pending access requests can be decided");
        }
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

    public String getRequesterUsername() {
        return requesterUsername;
    }

    public String getJustification() {
        return justification;
    }

    public AccessRequestStatus getStatus() {
        return status;
    }

    public String getApproverUsername() {
        return approverUsername;
    }

    public String getDecisionComment() {
        return decisionComment;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getDecidedAt() {
        return decidedAt;
    }
}
