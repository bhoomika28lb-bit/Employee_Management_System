package com.sb.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class Salary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer salaryId;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private double basicSalary;
    private double hra;
    private double allowances;
    private double deductions;
    private double netSalary;

    private LocalDate paymentDate;
    private int month;
    private int year;

    public Salary() {
		super();
		// TODO Auto-generated constructor stub
	}
    
	public Salary(Integer salaryId, Employee employee, double basicSalary, double hra, double allowances,
			double deductions, double netSalary, LocalDate paymentDate, int month, int year) {
		super();
		this.salaryId = salaryId;
		this.employee = employee;
		this.basicSalary = basicSalary;
		this.hra = hra;
		this.allowances = allowances;
		this.deductions = deductions;
		this.netSalary = netSalary;
		this.paymentDate = paymentDate;
		this.month = month;
		this.year = year;
	}



	public Integer getSalaryId() {
        return salaryId;
    }
    public void setSalaryId(Integer salaryId) {
        this.salaryId = salaryId;
    }

    public Employee getEmployee() {
        return employee;
    }
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public double getBasicSalary() {
        return basicSalary;
    }
    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double getHra() {
        return hra;
    }
    public void setHra(double hra) {
        this.hra = hra;
    }

    public double getAllowances() {
        return allowances;
    }
    public void setAllowances(double allowances) {
        this.allowances = allowances;
    }

    public double getDeductions() {
        return deductions;
    }
    public void setDeductions(double deductions) {
        this.deductions = deductions;
    }

    public double getNetSalary() {
        return netSalary;
    }
    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public int getMonth() {
        return month;
    }
    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }

	@Override
	public String toString() {
		return "Salary [salaryId=" + salaryId + ", employee=" + employee + ", basicSalary=" + basicSalary + ", hra="
				+ hra + ", allowances=" + allowances + ", deductions=" + deductions + ", netSalary=" + netSalary
				+ ", paymentDate=" + paymentDate + ", month=" + month + ", year=" + year + "]";
	}
}