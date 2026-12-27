package com.sb.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sb.entity.Department;

public interface DepartmentRepo extends JpaRepository<Department, Integer> {

    boolean existsByDepartmentName(String departmentName);

}
