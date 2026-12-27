
package com.sb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sb.entity.Department;
import com.sb.service.DepartmentService;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // Display Add Department Form
    // URL: localhost:8080/departments/add
    @GetMapping("/add")
    public String showAddDepartmentForm(Model model) {

        model.addAttribute("department", new Department());

        return "addDepartment";
    }

    // Save Department
    // URL: localhost:8080/departments/save
    @PostMapping("/save")
    public String saveDepartment(@ModelAttribute Department department) {

        departmentService.addDepartment(department);

        return "redirect:/departments/view";
    }

    // View All Departments
    // URL: localhost:8080/departments/view
    @GetMapping("/view")
    public String viewDepartments(Model model) {

        List<Department> departments =
                departmentService.getAllDepartments();

        model.addAttribute("departments", departments);

        return "viewDepartments";
    }

    // Display Update Department Form
    // URL: localhost:8080/departments/edit/1
    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable int id, Model model) {

        Department department = departmentService.getDepartmentById(id)
                .orElseThrow(() ->
                    new RuntimeException("Department not found"));

        model.addAttribute("department", department);

        return "updateDepartment";
    }

    // Update Department
    // URL: localhost:8080/departments/update
    @PostMapping("/update")
    public String updateDepartment(
            @ModelAttribute Department department) {

        departmentService.updateDepartment(department);

        return "redirect:/departments/view";
    }

    // Delete Department
    // URL: localhost:8080/departments/delete/1
    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable int id) {

        departmentService.deleteDepartment(id);

        return "redirect:/departments/view";
    }

    // Search Department
    // URL: localhost:8080/departments/search?id=1
    @GetMapping("/search")
    public String searchDepartment(
            @RequestParam(required = false) Integer id,
            Model model) {

        if (id != null) {

            Department department = departmentService
                    .getDepartmentById(id)
                    .orElse(null);

            model.addAttribute("department", department);
        }

        return "searchDepartment";
    }
    
 // Department Home
 // URL: localhost:8080/departments
 @GetMapping
 public String departmentHome() {
     return "redirect:/departments/view";
 }
}
