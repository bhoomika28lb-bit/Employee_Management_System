package com.sb.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sb.entity.Admin;

public interface AdminRepo extends JpaRepository<Admin, Integer> {

    Optional<Admin> findByEmail(String email);

    Optional<Admin> findByFullNameContainingIgnoreCase(String name);

    boolean existsByEmail(String email);
}