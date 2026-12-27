package com.sb.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer leaveId;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
    private String leaveType;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String reason;
    private LocalDate appliedDate;
    private String status = "PENDING";
    private String hrRemarks;

    public LeaveRequest() {
        super();
    }
    
    public LeaveRequest(Integer leaveId, Employee employee, String leaveType, LocalDate fromDate, LocalDate toDate,
			String reason, LocalDate appliedDate, String status, String hrRemarks) {
		super();
		this.leaveId = leaveId;
		this.employee = employee;
		this.leaveType = leaveType;
		this.fromDate = fromDate;
		this.toDate = toDate;
		this.reason = reason;
		this.appliedDate = appliedDate;
		this.status = status;
		this.hrRemarks = hrRemarks;
	}

	public Integer getLeaveId() {
        return leaveId;
    }
    public void setLeaveId(Integer leaveId) {
        this.leaveId = leaveId;
    }

    public Employee getEmployee() {
        return employee;
    }
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getLeaveType() {
        return leaveType;
    }
    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }
    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }
    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    public String getReason() {
        return reason;
    }
    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDate getAppliedDate() {
        return appliedDate;
    }
    public void setAppliedDate(LocalDate appliedDate) {
        this.appliedDate = appliedDate;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getHrRemarks() {
        return hrRemarks;
    }
    public void setHrRemarks(String hrRemarks) {
        this.hrRemarks = hrRemarks;
    }

	@Override
	public String toString() {
		return "LeaveRequest [leaveId=" + leaveId + ", employee=" + employee + ", leaveType=" + leaveType
				+ ", fromDate=" + fromDate + ", toDate=" + toDate + ", reason=" + reason + ", appliedDate="
				+ appliedDate + ", status=" + status + ", hrRemarks=" + hrRemarks + "]";
	}
}
