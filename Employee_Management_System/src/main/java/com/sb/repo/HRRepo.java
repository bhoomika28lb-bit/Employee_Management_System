package com.sb.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sb.entity.HR;

public interface HRRepo extends JpaRepository<HR, Integer> {

    Optional<HR> findByEmail(String email);

    Optional<HR> findByFullNameContainingIgnoreCase(String name);

    boolean existsByEmail(String email);
}