package com.techpixe.ehr.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
//@Table(name = "add_job_details")
public class AddJobDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long jobId;

	@Column(nullable = false)
	private String jobTitle;

	// private List<String> jobkeyskills;

	private LocalDate createdAt;

	@Column(nullable = false)
	private int yearsOfExperience;

	@Column(nullable = false)
	private int noOfVacancies;

	@Column(nullable = false)
	private String overallPercentage;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "user_Id")
	@JsonBackReference
	private HR user;
	public long getJobId() {
		return jobId;
	}
	public void setJobId(long jobId) {
		this.jobId = jobId;
	}
	public String getJobTitle() {
		return jobTitle;
	}
	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	public int getYearsOfExperience() {
		return yearsOfExperience;
	}
	public void setYearsOfExperience(int yearsOfExperience) {
		this.yearsOfExperience = yearsOfExperience;
	}
	public int getNoOfVacancies() {
		return noOfVacancies;
	}
	public void setNoOfVacancies(int noOfVacancies) {
		this.noOfVacancies = noOfVacancies;
	}
	public String getOverallPercentage() {
		return overallPercentage;
	}
	public void setOverallPercentage(String overallPercentage) {
		this.overallPercentage = overallPercentage;
	}
	public HR getUser() {
		return user;
	}
	public void setUser(HR user) {
		this.user = user;
	}
	
	
	

}
