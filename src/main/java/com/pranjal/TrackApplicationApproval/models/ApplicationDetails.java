package com.pranjal.TrackApplicationApproval.models;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Component
public class ApplicationDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int appid;
	private String username;
	private String pendingBy;
	private String status;
	private String details;
	private String appliedBy;
	private String department;
	private int pendingLevel=1;
	
	
	public int getPendingLevel() {
		return pendingLevel;
	}
	public void setPendingLevel(int pendingLevel) {
		this.pendingLevel = pendingLevel;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getAppliedBy() {
		return appliedBy;
	}
	public void setAppliedBy(String appliedBy) {
		this.appliedBy = appliedBy;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPendingBy() {
		return pendingBy;
	}
	public int getAppid() {
		return appid;
	}
	public void setPendingBy(String pendingBy) {
		this.pendingBy = pendingBy;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
	}
	@Override
	public String toString() {
		return "ApplicationDetails [username=" + username + ", pendingBy=" + pendingBy + ", status=" + status
				+ ", details=" + details + "]";
	}
	
	
	
}
