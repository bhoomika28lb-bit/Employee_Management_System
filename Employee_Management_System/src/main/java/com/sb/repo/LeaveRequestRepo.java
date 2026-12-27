package com.sb.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sb.entity.LeaveRequest;

public interface LeaveRequestRepo
        extends JpaRepository<LeaveRequest, Integer> {

    List<LeaveRequest>
    findByEmployee_EmployeeIdOrderByAppliedDateDesc(int employeeId);
}