package com.deloitte.Its.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.Its.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<User> findFirstByNameIgnoreCase(String name);
    
}
