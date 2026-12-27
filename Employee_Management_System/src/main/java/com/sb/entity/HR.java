package com.sb.entity;

import jakarta.persistence.*;

@Entity
public class HR {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int hrId;
    private String fullName;
    @Column(unique = true)
    private String email;
    private String password;
    private Boolean active = true;
    
	public HR() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public HR(int hrId, String fullName, String email, String password, Boolean active) {
		super();
		this.hrId = hrId;
		this.fullName = fullName;
		this.email = email;
		this.password = password;
		this.active = active;
	}
	
	public int getHrId() {
		return hrId;
	}
	public void setHrId(int hrId) {
		this.hrId = hrId;
	}
	
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	public Boolean getActive() {
		return active;
	}
	public void setActive(Boolean active) {
		this.active = active;
	}
	
	@Override
	public String toString() {
		return "HR [hrId=" + hrId + ", fullName=" + fullName + ", email=" + email + ", password=" + password
				+ ", active=" + active + "]";
	}
}