package com.sb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sb.entity.Salary;
import com.sb.service.EmployeeService;
import com.sb.service.SalaryService;

@Controller
@RequestMapping("/salary")
public class SalaryController {

    @Autowired
    private SalaryService salaryService;

    @Autowired
    private EmployeeService employeeService;

    // Show add salary form
    //localhost:8080/salary/add
    @GetMapping("/add")
    public String showAddSalary(Model model) {

        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("salary", new Salary());

        return "addSalary";
    }

    // Save salary
    //localhost:8080/salary/save
    @PostMapping("/save")
    public String saveSalary(
            @RequestParam int employeeId,
            @ModelAttribute Salary salary) {

        salaryService.addSalary(salary, employeeId);

        return "redirect:/salary/view";
    }

    // View all salaries
    //localhost:8080/salary/view
    @GetMapping("/view")
    public String viewSalary(Model model) {

        List<Salary> salaries = salaryService.getAllSalaries();

        model.addAttribute("salaries", salaries);

        return "viewSalary";
    }

    // Search salary by employee ID
    //localhost:8080/salary/search?employeeId=3
    @GetMapping("/search")
    public String searchSalary(
            @RequestParam(required = false) Integer employeeId,
            Model model) {

        if (employeeId != null) {

            List<Salary> salaries =
                    salaryService.getSalaryByEmployeeId(employeeId);

            model.addAttribute("salaries", salaries);
            model.addAttribute("searched", true);

        } else {
            model.addAttribute("searched", false);
        }

        return "searchSalary";
    }
    

    // Show update form
    //localhost:8080/salary/edit/1
    @GetMapping("/edit/{id}")
    public String showUpdateSalary(
            @PathVariable int id, Model model) {

        Salary salary = salaryService.getSalaryById(id)
                .orElseThrow(() ->
                new RuntimeException("Salary record not found"));

        model.addAttribute("salary", salary);

        return "updateSalary";
    }

    // Update salary
    //localhost:8080/salary/update
    @PostMapping("/update")
    public String updateSalary(@ModelAttribute Salary salary) {

        salaryService.updateSalary(salary);

        return "redirect:/salary/view";
    }

    // Delete salary
    //localhost:8080/salary/delete/1
    @GetMapping("/delete/{id}")
    public String deleteSalary(@PathVariable int id) {

        salaryService.deleteSalary(id);

        return "redirect:/salary/view";
    }
}