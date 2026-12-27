package com.sb.service;

import java.util.List;
import com.sb.entity.LeaveRequest;

public interface LeaveRequestService {

    LeaveRequest applyLeave(LeaveRequest leave, int employeeId);

    List<LeaveRequest> getAllLeaves();

    List<LeaveRequest> getLeavesByEmployeeId(int employeeId);

    LeaveRequest updateLeaveStatus(
            int leaveId, String status, String hrRemarks);
}