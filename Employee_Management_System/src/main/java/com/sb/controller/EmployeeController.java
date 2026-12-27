package com.sb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sb.entity.Employee;
import com.sb.service.DepartmentService;
import com.sb.service.EmployeeService;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
	
	@Autowired
	private DepartmentService departmentService;

	//=========View All Employees===========
	//localhost:8080/employees/view
	@GetMapping("/view")
	public String viewEmployees(Model model) {

	    List<Employee> employees = employeeService.getAllEmployees();

	    model.addAttribute("employees", employees);

	    return "viewEmployees";
	}

	//==========Display Add Employee Form==========
	//localhost:8080/employees/add
	@GetMapping("/add")
	public String showAddEmployeeForm(Model model) {

	    model.addAttribute("employee", new Employee());

	    model.addAttribute("departments",
	            departmentService.getAllDepartments());

	    return "addEmployee";
	}
	
	//==========Save Employee============
	//localhost:8080/employees/save
	@PostMapping("/save")
	public String saveEmployee(@ModelAttribute Employee employee) {

	    employeeService.addEmployee(employee);

	    return "redirect:/employees/view";
	}

	//=====delete employee=====
	//localhost:8080/employees/delete/1
	@GetMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable int id) {
	    employeeService.deleteEmployee(id);
	    return "redirect:/employees/view";
	}
	
	//=====edit employee======
	//localhost:8080/employees/edit/1
	@GetMapping("/edit/{id}")
	public String showUpdateForm(@PathVariable int id, Model model) {

	    Employee employee = employeeService.getEmployeeById(id)
	            .orElse(null);

	    if (employee == null) {
	        return "redirect:/employees/view";
	    }

	    model.addAttribute("employee", employee);

	    model.addAttribute("departments",
	            departmentService.getAllDepartments());

	    return "updateEmployee";
	}
	
	//=====update employee======
	//localhost:8080/employees/update
	@PostMapping("/update")
	public String updateEmployee(@ModelAttribute Employee employee) {
	    employeeService.updateEmployee(employee);
	    return "redirect:/employees/view";
	}
	
	//=====search employee======
	//localhost:8080/employees/search
	@GetMapping("/search")
	public String searchEmployee(
	        @RequestParam(required = false) Integer id,
	        Model model) {

	    model.addAttribute("searched", id != null);

	    if (id != null) {
	        Employee employee = employeeService
	                .getEmployeeById(id)
	                .orElse(null);

	        model.addAttribute("employee", employee);
	    }

	    return "searchEmployee";
	}
}
