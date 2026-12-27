package com.sb.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sb.entity.Department;
import com.sb.repo.DepartmentRepo;
import com.sb.service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepo departmentRepo;

    @Override
    public Department addDepartment(Department department) {
        return departmentRepo.save(department);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepo.findAll();
    }

    @Override
    public Optional<Department> getDepartmentById(int id) {
        return departmentRepo.findById(id);
    }

    @Override
    public Department updateDepartment(Department department) {
        return departmentRepo.save(department);
    }

    @Override
    public void deleteDepartment(int id) {
        departmentRepo.deleteById(id);
    }

    @Override
    public boolean existsByDepartmentName(String name) {
        return departmentRepo.existsByDepartmentName(name);
    }
}
