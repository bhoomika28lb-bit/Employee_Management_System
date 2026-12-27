package com.sb.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer attendanceId;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private LocalDate attendanceDate;
    private String status;
    private String remarks;

    // HR Approval
    private String hrApproval = "PENDING";

    public Attendance() {
        super();
    }

    public Attendance(Integer attendanceId, Employee employee,
            LocalDate attendanceDate, String status, String remarks) {
        super();
        this.attendanceId = attendanceId;
        this.employee = employee;
        this.attendanceDate = attendanceDate;
        this.status = status;
        this.remarks = remarks;
        this.hrApproval = "PENDING";
    }

    public Integer getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(Integer attendanceId) {
        this.attendanceId = attendanceId;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getHrApproval() {
        return hrApproval;
    }

    public void setHrApproval(String hrApproval) {
        this.hrApproval = hrApproval;
    }

    @Override
    public String toString() {
        return "Attendance [attendanceId=" + attendanceId
                + ", employee=" + employee
                + ", attendanceDate=" + attendanceDate
                + ", status=" + status
                + ", remarks=" + remarks
                + ", hrApproval=" + hrApproval + "]";
    }
}
