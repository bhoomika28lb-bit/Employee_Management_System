package com.sb.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sb.entity.Attendance;

@Repository
public interface AttendanceRepo extends JpaRepository<Attendance, Integer> {

    List<Attendance> findByEmployee_EmployeeIdOrderByAttendanceDateDesc(
            int employeeId);
    
    
}