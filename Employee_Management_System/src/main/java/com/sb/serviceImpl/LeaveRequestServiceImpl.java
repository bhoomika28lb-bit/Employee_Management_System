package com.sb.serviceImpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sb.entity.Employee;
import com.sb.entity.LeaveRequest;
import com.sb.repo.EmployeeRepo;
import com.sb.repo.LeaveRequestRepo;
import com.sb.service.LeaveRequestService;

@Service
public class LeaveRequestServiceImpl
        implements LeaveRequestService {

    @Autowired
    private LeaveRequestRepo leaveRequestRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    // Apply Leave
    @Override
    public LeaveRequest applyLeave(
            LeaveRequest leave, int employeeId) {

        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        leave.setEmployee(employee);
        leave.setAppliedDate(LocalDate.now());
        leave.setStatus("PENDING");

        return leaveRequestRepo.save(leave);
    }

    // View All Leaves - HR
    @Override
    public List<LeaveRequest> getAllLeaves() {
        return leaveRequestRepo.findAll();
    }

    // View Employee's Own Leaves
    @Override
    public List<LeaveRequest> getLeavesByEmployeeId(
            int employeeId) {

        return leaveRequestRepo
                .findByEmployee_EmployeeIdOrderByAppliedDateDesc(
                        employeeId);
    }

    // HR Approve or Reject Leave
    @Override
    public LeaveRequest updateLeaveStatus(
            int leaveId, String status, String hrRemarks) {

        LeaveRequest leave = leaveRequestRepo.findById(leaveId)
                .orElseThrow(() ->
                        new RuntimeException("Leave request not found"));

        leave.setStatus(status);
        leave.setHrRemarks(hrRemarks);

        return leaveRequestRepo.save(leave);
    }
}