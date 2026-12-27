package com.sb.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sb.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

	Optional<Employee> findByEmail(String email);
}
