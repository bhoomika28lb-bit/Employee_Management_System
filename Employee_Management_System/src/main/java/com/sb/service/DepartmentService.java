package com.sb.service;

import java.util.List;
import java.util.Optional;

import com.sb.entity.Department;

public interface DepartmentService {

    Department addDepartment(Department department);

    List<Department> getAllDepartments();

    Optional<Department> getDepartmentById(int id);

    Department updateDepartment(Department department);

    void deleteDepartment(int id);

    boolean existsByDepartmentName(String name);
}
