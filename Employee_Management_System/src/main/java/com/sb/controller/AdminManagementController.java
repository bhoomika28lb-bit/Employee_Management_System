package com.sb.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sb.entity.Admin;
import com.sb.service.AdminService;

@Controller
@RequestMapping("/admins")
public class AdminManagementController {

    @Autowired
    private AdminService adminService;

    private boolean isHRLoggedIn(HttpSession session) {
        return "HR".equals(session.getAttribute("userRole"));
    }

    @GetMapping("/add")
    public String addAdmin(HttpSession session, Model model) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        model.addAttribute("admin", new Admin());

        return "addAdmin";
    }

    @PostMapping("/save")
    public String saveAdmin(
            @ModelAttribute Admin admin,
            HttpSession session,
            Model model) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        try {
            adminService.saveAdmin(admin);
            return "redirect:/admins/view";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("admin", admin);
            return "addAdmin";
        }
    }

    @GetMapping("/view")
    public String viewAdmins(HttpSession session, Model model) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        model.addAttribute("admins", adminService.getAllAdmins());

        return "viewAdmin";
    }

    @GetMapping("/search")
    public String searchAdmin(
            @RequestParam(required = false) String name,
            HttpSession session,
            Model model) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        if (name != null && !name.isBlank()) {
            model.addAttribute("admin", adminService.searchAdmin(name).orElse(null));
            model.addAttribute("searched", true);
        } else {
            model.addAttribute("searched", false);
        }

        return "searchAdmin";
    }

    @GetMapping("/edit/{id}")
    public String editAdmin(
            @PathVariable int id,
            HttpSession session,
            Model model) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        Admin admin = adminService.getAdminById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        model.addAttribute("admin", admin);

        return "updateAdmin";
    }

    @PostMapping("/update")
    public String updateAdmin(
            @ModelAttribute Admin admin,
            HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        adminService.updateAdmin(admin);

        return "redirect:/admins/view";
    }

    @PostMapping("/status/{id}")
    public String changeStatus(
            @PathVariable int id,
            HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        adminService.changeStatus(id);

        return "redirect:/admins/view";
    }

    @PostMapping("/delete/{id}")
    public String deleteAdmin(
            @PathVariable int id,
            HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        adminService.deleteAdmin(id);

        return "redirect:/admins/view";
    }
    
 // Create first Admin account
    @GetMapping("/createFirstAdmin")
    public String createFirstAdmin(Model model) {

        if (adminService.getAllAdmins().isEmpty()) {

            Admin admin = new Admin();

            admin.setFullName("System Admin");
            admin.setEmail("admin@gmail.com");
            admin.setPassword("Admin@123");
            admin.setActive(true);

            adminService.saveAdmin(admin);

            return "redirect:/auth/login";
        }

        return "redirect:/auth/login";
    }
}
