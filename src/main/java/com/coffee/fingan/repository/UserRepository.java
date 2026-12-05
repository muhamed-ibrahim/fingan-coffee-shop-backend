package com.coffee.fingan.repository;

import com.coffee.fingan.entity.User;
import com.coffee.fingan.entity.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
    Page<User> findByRole(Role role, Pageable pageable);
    Page<User> findByIsActive(boolean active , Pageable pageable);
    Page<User> findByRoleAndIsActive(Role role, boolean active, Pageable pageable);
}
