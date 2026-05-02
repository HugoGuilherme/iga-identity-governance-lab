package com.hugo.igalab.identity.entity;

import java.time.Instant;

import com.hugo.igalab.identity.enums.IdentityStatus;
import com.hugo.igalab.shared.exception.BusinessException;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "identities")
public class Identity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private String jobTitle;

    @Column(nullable = false)
    private String managerUsername;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IdentityStatus status;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    protected Identity() {
    }

    public Identity(
            String fullName,
            String email,
            String username,
            String department,
            String jobTitle,
            String managerUsername
    ) {
        this.fullName = fullName;
        this.email = email;
        this.username = username;
        this.department = department;
        this.jobTitle = jobTitle;
        this.managerUsername = managerUsername;
        this.status = IdentityStatus.PENDING;
    }

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public void approveJoiner() {
        if (this.status != IdentityStatus.PENDING) {
            throw new BusinessException("Only pending identities can be approved");
        }

        this.status = IdentityStatus.ACTIVE;
    }

    public void move(String department, String jobTitle, String managerUsername) {
        if (this.status != IdentityStatus.ACTIVE) {
            throw new BusinessException("Only active identities can be moved");
        }

        this.department = department;
        this.jobTitle = jobTitle;
        this.managerUsername = managerUsername;
    }

    public void terminate() {
        if (this.status == IdentityStatus.TERMINATED) {
            throw new BusinessException("Identity is already terminated");
        }

        this.status = IdentityStatus.TERMINATED;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getDepartment() {
        return department;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getManagerUsername() {
        return managerUsername;
    }

    public IdentityStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
