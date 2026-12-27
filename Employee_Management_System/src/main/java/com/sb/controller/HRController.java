package com.sb.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/hr")
public class HRController {

    // HR Dashboard
    // URL: localhost:8080/hr/dashboard
    @GetMapping("/dashboard")
    public String hrDashboard(HttpSession session, Model model) {

        if (session.getAttribute("userId") == null ||
            !"HR".equals(session.getAttribute("userRole"))) {

            return "redirect:/auth/login?role=HR";
        }

        model.addAttribute("userName",
                session.getAttribute("userName"));

        return "hrDashboard";
    }
}
