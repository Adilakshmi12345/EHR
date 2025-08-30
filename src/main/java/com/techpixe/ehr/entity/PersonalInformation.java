package com.techpixe.ehr.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
////@Table(name = "personal_information")
public class PersonalInformation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long candidateId;

	private String Name;
	private String MobileNumber;
	private String EmailID;
	private int result;
	private LocalDate interviewDate;
	private LocalTime interviewTime;
	private String jobRole;
	private String examId;
	private String status;
	private String yearsOfExperince;
	private boolean examStatus;
	@Lob
	@Column(columnDefinition = "TEXT")
	private String resumeTextData;
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] resume; // Store the resume file as a byte array

	// @JsonIgnoreProperties("personalInformation")
	@OneToMany(mappedBy = "personalInformation", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	@JsonManagedReference
	private List<Question> Questions = new ArrayList<>();

	@ManyToOne
	@JsonIgnore
	@JoinColumn(name = "interview_Id")
	private Interview interview;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "user_Id")
	@JsonBackReference
	private HR user;

	public Long getCandidateId() {
		return candidateId;
	}

	public void setCandidateId(Long candidateId) {
		this.candidateId = candidateId;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public String getMobileNumber() {
		return MobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		MobileNumber = mobileNumber;
	}

	public String getEmailID() {
		return EmailID;
	}

	public void setEmailID(String emailID) {
		EmailID = emailID;
	}

	public int getResult() {
		return result;
	}

	public void setResult(int result) {
		this.result = result;
	}

	public LocalDate getInterviewDate() {
		return interviewDate;
	}

	public void setInterviewDate(LocalDate interviewDate) {
		this.interviewDate = interviewDate;
	}

	public LocalTime getInterviewTime() {
		return interviewTime;
	}

	public void setInterviewTime(LocalTime interviewTime) {
		this.interviewTime = interviewTime;
	}

	public String getJobRole() {
		return jobRole;
	}

	public void setJobRole(String jobRole) {
		this.jobRole = jobRole;
	}

	public String getExamId() {
		return examId;
	}

	public void setExamId(String examId) {
		this.examId = examId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean isExamStatus() {
		return examStatus;
	}

	public void setExamStatus(boolean examStatus) {
		this.examStatus = examStatus;
	}

	public String getResumeTextData() {
		return resumeTextData;
	}

	public void setResumeTextData(String resumeTextData) {
		this.resumeTextData = resumeTextData;
	}

	public byte[] getResume() {
		return resume;
	}

	public void setResume(byte[] resume) {
		this.resume = resume;
	}

	public List<Question> getQuestions() {
		return Questions;
	}

	public void setQuestions(List<Question> questions) {
		Questions = questions;
	}

	public Interview getInterview() {
		return interview;
	}

	public void setInterview(Interview interview) {
		this.interview = interview;
	}

	public HR getUser() {
		return user;
	}

	public void setUser(HR user) {
		this.user = user;
	}

}
