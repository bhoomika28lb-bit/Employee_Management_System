package com.sb.service;

import java.util.List;

import com.sb.entity.Attendance;

public interface AttendanceService {

    Attendance markAttendance(Attendance attendance, int employeeId);

    List<Attendance> getAllAttendance();

    List<Attendance> getAttendanceByEmployeeId(int employeeId);
    
    Attendance updateHrApproval(Integer attendanceId, String approval);
}
