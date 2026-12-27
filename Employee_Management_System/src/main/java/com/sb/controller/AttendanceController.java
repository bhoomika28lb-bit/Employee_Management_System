
package com.sb.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sb.entity.Attendance;
import com.sb.entity.Employee;
import com.sb.service.AttendanceService;
import com.sb.service.EmployeeService;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private EmployeeService employeeService;

    // Open Attendance Home
    // localhost:8080/attendance
    @GetMapping
    public String attendanceHome() {
        return "redirect:/attendance/view";
    }

    // Display Mark Attendance Form
    // localhost:8080/attendance/mark
    @GetMapping("/mark")
    public String showMarkAttendanceForm(Model model) {

        List<Employee> employees = employeeService.getAllEmployees();

        model.addAttribute("employees", employees);
        model.addAttribute("attendance", new Attendance());
        model.addAttribute("today", LocalDate.now());

        return "markAttendance";
    }

    // Save Attendance
    // localhost:8080/attendance/save
    @PostMapping("/save")
    public String saveAttendance(
            @RequestParam int employeeId,
            @RequestParam LocalDate attendanceDate,
            @RequestParam String status,
            @RequestParam(required = false) String remarks) {

        Attendance attendance = new Attendance();

        attendance.setAttendanceDate(attendanceDate);
        attendance.setStatus(status);
        attendance.setRemarks(remarks);

        attendanceService.markAttendance(attendance, employeeId);

        return "redirect:/attendance/view";
    }

    // View All Attendance
    // localhost:8080/attendance/view
    @GetMapping("/view")
    public String viewAttendance(Model model) {

        List<Attendance> attendanceList =
                attendanceService.getAllAttendance();

        model.addAttribute("attendanceList", attendanceList);

        return "viewAttendance";
    }

    // Search Attendance
    // localhost:8080/attendance/search
    @GetMapping("/search")
    public String searchAttendance(
            @RequestParam(required = false) Integer employeeId,
            Model model) {

        if (employeeId != null) {

            List<Attendance> attendanceList =
                    attendanceService.getAttendanceByEmployeeId(employeeId);

            model.addAttribute("attendanceList", attendanceList);
            model.addAttribute("searched", true);
        }

        return "searchAttendance";
    }

    // HR Approve Attendance
    @PostMapping("/approve/{id}")
    public String approveAttendance(@PathVariable Integer id) {

        attendanceService.updateHrApproval(id, "APPROVED");

        return "redirect:/attendance/view";
    }

    // HR Reject Attendance
    @PostMapping("/reject/{id}")
    public String rejectAttendance(@PathVariable Integer id) {

        attendanceService.updateHrApproval(id, "REJECTED");

        return "redirect:/attendance/view";
    }
}
