package com.hugo.igalab.access.role.repository;

import com.hugo.igalab.access.role.entity.BusinessRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusinessRoleRepository extends JpaRepository<BusinessRole, Long> {

    boolean existsByName(String name);

    Optional<BusinessRole> findByName(String name);
}
