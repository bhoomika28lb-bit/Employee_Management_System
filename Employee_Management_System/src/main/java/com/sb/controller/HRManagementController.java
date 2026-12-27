package com.sb.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sb.entity.HR;
import com.sb.service.HRService;

@Controller
@RequestMapping("/hrs")
public class HRManagementController {

    @Autowired
    private HRService hrService;

    // Check HR login
    private boolean isHRLoggedIn(HttpSession session) {

        String role = (String) session.getAttribute("userRole");

        return role != null && role.equals("HR");
    }

    // Add HR page
    @GetMapping("/add")
    public String addHRPage(Model model, HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        model.addAttribute("hr", new HR());

        return "addHR";
    }

    // Save HR
    @PostMapping("/save")
    public String saveHR(
            @ModelAttribute HR hr,
            Model model,
            HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        try {
            hrService.saveHR(hr);
            return "redirect:/hrs/view";

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());
            model.addAttribute("hr", hr);

            return "addHR";
        }
    }

    // View all HR
    @GetMapping("/view")
    public String viewHR(Model model, HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        model.addAttribute("hrList", hrService.getAllHR());

        return "viewHR";
    }

    // Search HR by name
    @GetMapping("/search")
    public String searchHR(
            @RequestParam String name,
            Model model,
            HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        model.addAttribute("hr",
                hrService.searchHR(name).orElse(null));

        return "searchHR";
    }

    // Edit HR
    @GetMapping("/edit/{id}")
    public String editHR(
            @PathVariable int id,
            Model model,
            HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        HR hr = hrService.getHRById(id)
                .orElseThrow(() -> new RuntimeException("HR not found"));

        model.addAttribute("hr", hr);

        return "updateHR";
    }

    // Update HR
    @PostMapping("/update")
    public String updateHR(
            @ModelAttribute HR hr,
            HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        hrService.updateHR(hr);

        return "redirect:/hrs/view";
    }

    // Delete HR
    @PostMapping("/delete/{id}")
    public String deleteHR(
            @PathVariable int id,
            HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        hrService.deleteHR(id);

        return "redirect:/hrs/view";
    }

    // Activate / Deactivate HR
    @PostMapping("/status/{id}")
    public String changeStatus(
            @PathVariable int id,
            HttpSession session) {

        if (!isHRLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        hrService.changeStatus(id);

        return "redirect:/hrs/view";
    }
    
 // Create first HR account
    @GetMapping("/createFirstHR")
    public String createFirstHR(Model model) {

        if (hrService.getAllHR().isEmpty()) {

            HR hr = new HR();

            hr.setFullName("HR Manager");
            hr.setEmail("hr@gmail.com");
            hr.setPassword("Hr@123");
            hr.setActive(true);

            hrService.saveHR(hr);

            return "redirect:/auth/login";
        }

        return "redirect:/auth/login";
    }
}
