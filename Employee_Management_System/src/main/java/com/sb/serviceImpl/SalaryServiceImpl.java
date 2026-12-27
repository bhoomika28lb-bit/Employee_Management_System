package com.sb.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sb.entity.Employee;
import com.sb.entity.LeaveRequest;
import com.sb.entity.Salary;
import com.sb.repo.EmployeeRepo;
import com.sb.repo.SalaryRepo;
import com.sb.service.SalaryService;

@Service
public class SalaryServiceImpl implements SalaryService {

    @Autowired
    private SalaryRepo salaryRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    @Override
    public Salary addSalary(Salary salary, int employeeId) {

        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() ->
                new RuntimeException("Employee not found"));

        salary.setEmployee(employee);

        double netSalary = salary.getBasicSalary()
                + salary.getHra()
                + salary.getAllowances()
                - salary.getDeductions();

        salary.setNetSalary(netSalary);

        return salaryRepo.save(salary);
    }

    @Override
    public List<Salary> getAllSalaries() {
        return salaryRepo.findAll();
    }

    @Override
    public Optional<Salary> getSalaryById(int id) {
        return salaryRepo.findById(id);
    }

    @Override
    public List<Salary> getSalaryByEmployeeId(int employeeId) {
        return salaryRepo.findByEmployee_EmployeeId(employeeId);
    }

    @Override
    public Salary updateSalary(Salary salary) {

        Salary existingSalary = salaryRepo.findById(
                salary.getSalaryId())
                .orElseThrow(() ->
                new RuntimeException("Salary record not found"));

        existingSalary.setBasicSalary(salary.getBasicSalary());
        existingSalary.setHra(salary.getHra());
        existingSalary.setAllowances(salary.getAllowances());
        existingSalary.setDeductions(salary.getDeductions());
        existingSalary.setPaymentDate(salary.getPaymentDate());
        existingSalary.setMonth(salary.getMonth());
        existingSalary.setYear(salary.getYear());

        double netSalary = existingSalary.getBasicSalary()
                + existingSalary.getHra()
                + existingSalary.getAllowances()
                - existingSalary.getDeductions();

        existingSalary.setNetSalary(netSalary);

        return salaryRepo.save(existingSalary);
    }

    @Override
    public void deleteSalary(int id) {
        salaryRepo.deleteById(id);
    }
   
}