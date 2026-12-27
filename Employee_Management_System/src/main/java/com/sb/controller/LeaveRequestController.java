package com.sb.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sb.entity.LeaveRequest;
import com.sb.service.EmployeeService;
import com.sb.service.LeaveRequestService;

@Controller
@RequestMapping("/leave")
public class LeaveRequestController {

    @Autowired
    private LeaveRequestService leaveRequestService;

    @Autowired
    private EmployeeService employeeService;

    // ======== Display Apply Leave Form ========
    // localhost:8080/leave/apply
    @GetMapping("/apply")
    public String showApplyLeaveForm(Model model) {

        model.addAttribute("employees",
                employeeService.getAllEmployees());

        model.addAttribute("leave", new LeaveRequest());

        model.addAttribute("today", LocalDate.now());

        return "applyLeave";
    }

    // ======== Save Leave Request ========
    // localhost:8080/leave/save
    @PostMapping("/save")
    public String saveLeave(
            @RequestParam int employeeId,
            @RequestParam String leaveType,
            @RequestParam LocalDate fromDate,
            @RequestParam LocalDate toDate,
            @RequestParam String reason) {

        LeaveRequest leave = new LeaveRequest();

        leave.setLeaveType(leaveType);
        leave.setFromDate(fromDate);
        leave.setToDate(toDate);
        leave.setReason(reason);

        leaveRequestService.applyLeave(leave, employeeId);

        return "redirect:/leave/view";
    }

    // ======== View All Leave Requests ========
    // localhost:8080/leave/view
    @GetMapping("/view")
    public String viewLeaves(Model model) {

        List<LeaveRequest> leaves =
        		leaveRequestService.getAllLeaves();

        model.addAttribute("leaves", leaves);

        return "viewLeaves";
    }

    // ======== Approve Leave ========
    // localhost:8080/leave/approve/1
    @PostMapping("/approve/{id}")
    public String approveLeave(
            @PathVariable int id,
            @RequestParam(required = false) String hrRemarks) {

    	leaveRequestService.updateLeaveStatus(
                id, "APPROVED", hrRemarks);

        return "redirect:/leave/view";
    }

    // ======== Reject Leave ========
    // localhost:8080/leave/reject/1
    @PostMapping("/reject/{id}")
    public String rejectLeave(
            @PathVariable int id,
            @RequestParam(required = false) String hrRemarks) {

    	leaveRequestService.updateLeaveStatus(
                id, "REJECTED", hrRemarks);

        return "redirect:/leave/view";
    }

    // ======== Search Leave By Employee ID ========
    // localhost:8080/leave/search
    @GetMapping("/search")
    public String searchLeave(
            @RequestParam(required = false) Integer employeeId,
            Model model) {

        if (employeeId != null) {

            List<LeaveRequest> leaves =
            		leaveRequestService.getLeavesByEmployeeId(employeeId);

            model.addAttribute("leaves", leaves);
            model.addAttribute("searched", true);
        }

        return "searchLeave";
    }
}
