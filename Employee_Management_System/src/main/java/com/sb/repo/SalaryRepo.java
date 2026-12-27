package com.sb.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sb.entity.Salary;

public interface SalaryRepo extends JpaRepository<Salary, Integer> {

    List<Salary> findByEmployee_EmployeeId(int employeeId);
    
}