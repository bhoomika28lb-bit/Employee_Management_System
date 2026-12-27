
package com.sb.controller;

import java.util.Optional;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sb.entity.HR;
import com.sb.entity.Admin;
import com.sb.entity.Employee;

import com.sb.repo.AdminRepo;
import com.sb.repo.EmployeeRepo;
import com.sb.repo.HRRepo;

@Controller
@RequestMapping("/auth")
public class LoginController {

    @Autowired
    private HRRepo hrRepo;

    @Autowired
    private AdminRepo adminRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Display Login Page
    @GetMapping("/login")
    public String showLogin(
            @RequestParam(defaultValue = "EMPLOYEE") String role,
            Model model) {

        model.addAttribute("role", role);

        return "login";
    }

    // Admin, HR and Employee Login
    @PostMapping("/loginUser")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String role,
            HttpServletRequest request,
            Model model) {

        // ADMIN LOGIN
        if ("ADMIN".equals(role)) {

            Optional<Admin> optionalAdmin =
                    adminRepo.findByEmail(email);

            if (optionalAdmin.isPresent()) {

                Admin admin = optionalAdmin.get();

                if (Boolean.TRUE.equals(admin.getActive())
                        && passwordEncoder.matches(
                                password, admin.getPassword())) {

                    HttpSession session = request.getSession(false);

                    if (session != null) {
                        session.invalidate();
                    }

                    session = request.getSession(true);

                    session.setAttribute("userId", admin.getAdminId());
                    session.setAttribute("userName", admin.getFullName());
                    session.setAttribute("userRole", "ADMIN");

                    return "redirect:/admin/dashboard";
                }
            }
        }

        // HR LOGIN
        else if ("HR".equals(role)) {

            Optional<HR> optionalHR =
                    hrRepo.findByEmail(email);

            if (optionalHR.isPresent()) {

                HR hr = optionalHR.get();

                if (Boolean.TRUE.equals(hr.getActive())
                        && passwordEncoder.matches(
                                password, hr.getPassword())) {

                    HttpSession session = request.getSession(false);

                    if (session != null) {
                        session.invalidate();
                    }

                    session = request.getSession(true);

                    session.setAttribute("userId", hr.getHrId());
                    session.setAttribute("userName", hr.getFullName());
                    session.setAttribute("userRole", "HR");

                    return "redirect:/hr/dashboard";
                }
            }
        }

        // EMPLOYEE LOGIN
        else if ("EMPLOYEE".equals(role)) {

            Optional<Employee> optionalEmployee =
                    employeeRepo.findByEmail(email);

            if (optionalEmployee.isPresent()) {

                Employee employee = optionalEmployee.get();

                if ("WORKING".equalsIgnoreCase(employee.getStatus())
                        && employee.getPassword() != null
                        && passwordEncoder.matches(
                                password, employee.getPassword())) {

                    HttpSession session = request.getSession(false);

                    if (session != null) {
                        session.invalidate();
                    }

                    session = request.getSession(true);

                    session.setAttribute(
                            "userId", employee.getEmployeeId());

                    session.setAttribute(
                            "userName", employee.getName());

                    session.setAttribute("userRole", "EMPLOYEE");

                    return "redirect:/employee/dashboard";
                }
            }
        }

        // INVALID LOGIN
        model.addAttribute("error", "Invalid email or password");
        model.addAttribute("role", role);

        return "login";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/auth/login";
    }
}
