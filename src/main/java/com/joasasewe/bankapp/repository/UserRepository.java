package com.joasasewe.bankapp.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.joasasewe.bankapp.model.User;

public interface UserRepository extends JpaRepository<User, UUID>{

    Optional<User> findByUsername(String userName);

    boolean existsByUsername(String username);
}
