package com.coffee.fingan.repository;

import com.coffee.fingan.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    public Boolean existsByEmail(String email);
    public Optional<User> findByEmail(String email);
}
