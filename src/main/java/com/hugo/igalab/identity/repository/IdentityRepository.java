package com.hugo.igalab.identity.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hugo.igalab.identity.entity.Identity;

public interface IdentityRepository extends JpaRepository<Identity, Long> {

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    Optional<Identity> findByUsername(String username);
}