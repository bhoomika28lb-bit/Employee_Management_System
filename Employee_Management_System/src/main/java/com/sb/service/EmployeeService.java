package com.sb.service;

import java.util.List;
import java.util.Optional;

import com.sb.entity.Employee;

public interface EmployeeService {

    Employee addEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Optional<Employee> getEmployeeById(int id);

    Employee updateEmployee(Employee employee);

    void deleteEmployee(int id);

    Employee setEmployeePassword(int id, String password);
}
