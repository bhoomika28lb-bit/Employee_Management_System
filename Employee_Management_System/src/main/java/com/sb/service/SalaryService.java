package com.sb.service;

import java.util.List;
import java.util.Optional;

import com.sb.entity.Salary;

public interface SalaryService {

    Salary addSalary(Salary salary, int employeeId);

    List<Salary> getAllSalaries();

    Optional<Salary> getSalaryById(int id);

    List<Salary> getSalaryByEmployeeId(int employeeId);

    Salary updateSalary(Salary salary);

    void deleteSalary(int id);
}