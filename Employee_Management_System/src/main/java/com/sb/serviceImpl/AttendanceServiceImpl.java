package com.sb.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sb.entity.Attendance;
import com.sb.entity.Employee;
import com.sb.repo.AttendanceRepo;
import com.sb.repo.EmployeeRepo;
import com.sb.service.AttendanceService;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepo attendanceRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    // Mark employee attendance
    @Override
    public Attendance markAttendance(Attendance attendance, int employeeId) {

        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() ->
                    new RuntimeException("Employee not found"));

        attendance.setEmployee(employee);

        return attendanceRepo.save(attendance);
    }

    // View all attendance
    @Override
    public List<Attendance> getAllAttendance() {

        return attendanceRepo.findAll();
    }

    // View attendance by employee ID
    @Override
    public List<Attendance> getAttendanceByEmployeeId(int employeeId) {

        return attendanceRepo
                .findByEmployee_EmployeeIdOrderByAttendanceDateDesc(employeeId);
    }
    
    @Override
    public Attendance updateHrApproval(Integer attendanceId, String approval) {

        Attendance attendance = attendanceRepo.findById(attendanceId)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));

        attendance.setHrApproval(approval);

        return attendanceRepo.save(attendance);
    }
}
