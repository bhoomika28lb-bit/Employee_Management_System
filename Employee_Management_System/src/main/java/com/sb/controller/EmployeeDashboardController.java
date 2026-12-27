package com.sb.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sb.entity.Employee;
import com.sb.entity.LeaveRequest;
import com.sb.entity.Salary;

import com.sb.service.EmployeeService;
import com.sb.service.AttendanceService;
import com.sb.service.LeaveRequestService;
import com.sb.service.SalaryService;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.pdf.PdfWriter;

@Controller
@RequestMapping("/employee")
public class EmployeeDashboardController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private LeaveRequestService leaveRequestService;

    @Autowired
    private SalaryService salaryService;

    // Check Employee Login
    private boolean isEmployeeLoggedIn(HttpSession session) {
        return session.getAttribute("userId") != null
                && "EMPLOYEE".equals(session.getAttribute("userRole"));
    }

    // Employee Dashboard
    @GetMapping("/dashboard")
    public String employeeDashboard(
            HttpSession session, Model model) {

        if (!isEmployeeLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        model.addAttribute("userName",
                session.getAttribute("userName"));

        model.addAttribute("userId",
                session.getAttribute("userId"));

        return "employeeDashboard";
    }

    // My Profile
    @GetMapping("/profile")
    public String viewMyProfile(
            HttpSession session, Model model) {

        if (!isEmployeeLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        Integer employeeId =
                (Integer) session.getAttribute("userId");

        Employee employee = employeeService
                .getEmployeeById(employeeId)
                .orElse(null);

        if (employee == null) {
            return "redirect:/auth/login";
        }

        model.addAttribute("employee", employee);

        return "employeeProfile";
    }

    // My Attendance
    @GetMapping("/attendance")
    public String viewMyAttendance(
            HttpSession session, Model model) {

        if (!isEmployeeLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        Integer employeeId =
                (Integer) session.getAttribute("userId");

        model.addAttribute("attendanceList",
                attendanceService.getAttendanceByEmployeeId(employeeId));

        return "employeeAttendance";
    }

    // My Leave Details
    @GetMapping("/leaves")
    public String viewMyLeaves(
            HttpSession session, Model model) {

        if (!isEmployeeLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        Integer employeeId =
                (Integer) session.getAttribute("userId");

        model.addAttribute("leaveList",
                leaveRequestService.getLeavesByEmployeeId(employeeId));

        return "employeeLeaves";
    }

    // My Salary Details
    @GetMapping("/salary")
    public String viewMySalary(
            HttpSession session, Model model) {

        if (!isEmployeeLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        Integer employeeId =
                (Integer) session.getAttribute("userId");

        model.addAttribute("salaryList",
                salaryService.getSalaryByEmployeeId(employeeId));

        return "employeeSalary";
    }

    // Display Apply Leave Form
    @GetMapping("/applyLeave")
    public String showApplyLeave(
            HttpSession session, Model model) {

        if (!isEmployeeLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        model.addAttribute("leave", new LeaveRequest());

        return "employeeApplyLeave";
    }

    // Save Employee Leave
    @PostMapping("/saveLeave")
    public String saveEmployeeLeave(
            @ModelAttribute("leave") LeaveRequest leave,
            HttpSession session) {

        if (!isEmployeeLoggedIn(session)) {
            return "redirect:/auth/login";
        }

        Integer employeeId =
                (Integer) session.getAttribute("userId");

        leaveRequestService.applyLeave(leave, employeeId);

        return "redirect:/employee/leaves";
    }

    // Download Employee Salary Slip
    @GetMapping("/salary-slip/{id}")
    public void downloadSalarySlip(
            @PathVariable int id,
            HttpSession session,
            HttpServletResponse response) throws IOException {

        Integer employeeId =
                (Integer) session.getAttribute("userId");

        if (employeeId == null ||
                !"EMPLOYEE".equals(session.getAttribute("userRole"))) {

            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        Salary salary = salaryService.getSalaryById(id).orElse(null);

        if (salary == null ||
                salary.getEmployee() == null ||
                !salary.getEmployee().getEmployeeId().equals(employeeId)) {

            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        response.setContentType("application/pdf");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=SalarySlip_" + id + ".pdf"
        );

        Document document = new Document();

        try {
            PdfWriter.getInstance(document, response.getOutputStream());

            document.open();

            Font heading = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD, 20);

            Paragraph title = new Paragraph(
                    "EMPLOYEE SALARY SLIP", heading);

            title.setAlignment(Element.ALIGN_CENTER);

            document.add(title);
            document.add(new Paragraph(" "));

            document.add(new Paragraph(
                    "Employee ID: " + employeeId));

            document.add(new Paragraph(
                    "Employee Name: " +
                    salary.getEmployee().getName()));

            document.add(new Paragraph(" "));

            document.add(new Paragraph(
                    "Salary ID: " + salary.getSalaryId()));

            document.add(new Paragraph(
                    "Basic Salary: Rs. " + salary.getBasicSalary()));

            document.add(new Paragraph(
                    "HRA: Rs. " + salary.getHra()));

            document.add(new Paragraph(
                    "Allowances: Rs. " + salary.getAllowances()));

            document.add(new Paragraph(
                    "Deductions: Rs. " + salary.getDeductions()));

            document.add(new Paragraph(" "));

            document.add(new Paragraph(
                    "Net Salary: Rs. " + salary.getNetSalary()));

            document.add(new Paragraph(
                    "Payment Date: " + salary.getPaymentDate()));

            document.add(new Paragraph(
                    "Month: " + salary.getMonth()));

            document.add(new Paragraph(
                    "Year: " + salary.getYear()));

        } finally {
            if (document.isOpen()) {
                document.close();
            }
        }
    }
}
