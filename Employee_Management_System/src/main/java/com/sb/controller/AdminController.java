package com.sb.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public String adminDashboard(
            HttpSession session, Model model) {

        String role = (String) session.getAttribute("userRole");

        if (!"ADMIN".equals(role)) {
            return "redirect:/auth/login";
        }

        model.addAttribute(
                "userName",
                session.getAttribute("userName")
        );

        return "adminDashboard";
    }
}
