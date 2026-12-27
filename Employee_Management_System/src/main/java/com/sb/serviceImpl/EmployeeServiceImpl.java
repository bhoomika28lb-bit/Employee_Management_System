package com.sb.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sb.entity.Employee;
import com.sb.repo.EmployeeRepo;
import com.sb.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Add Employee
    @Override
    public Employee addEmployee(Employee employee) {

        if (employee.getPassword() != null &&
                !employee.getPassword().isBlank()) {

            employee.setPassword(
                passwordEncoder.encode(employee.getPassword())
            );
        }

        return employeeRepo.save(employee);
    }

    // Get All Employees
    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

    // Get Employee By ID
    @Override
    public Optional<Employee> getEmployeeById(int id) {
        return employeeRepo.findById(id);
    }

    // Update Employee
    @Override
    public Employee updateEmployee(Employee employee) {

        Employee existing = employeeRepo.findById(employee.getEmployeeId())
                .orElseThrow(() ->
                    new RuntimeException("Employee not found"));

        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setPhone(employee.getPhone());
        existing.setDepartment(employee.getDepartment());
        existing.setDesignation(employee.getDesignation());
        existing.setSalary(employee.getSalary());
        existing.setStatus(employee.getStatus());

        return employeeRepo.save(existing);
    }

    // Delete Employee
    @Override
    public void deleteEmployee(int id) {
        employeeRepo.deleteById(id);
    }

    // Set Employee Password
    @Override
    public Employee setEmployeePassword(int id, String password) {

        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Employee not found"));

        employee.setPassword(passwordEncoder.encode(password));

        return employeeRepo.save(employee);
    }
}
