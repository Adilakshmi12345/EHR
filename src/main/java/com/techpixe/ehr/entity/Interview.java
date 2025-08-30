package com.techpixe.ehr.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
//@Table(name = "interview")
public class Interview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long interview_Id;
    private LocalDate interviewDate;
    private LocalTime interviewTime;
    private LocalTime endTime;

    @JsonManagedReference
    @OneToMany(mappedBy = "interview", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PersonalInformation> candidates = new ArrayList<>();

	public Long getInterview_Id() {
		return interview_Id;
	}

	public void setInterview_Id(Long interview_Id) {
		this.interview_Id = interview_Id;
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

	public LocalTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}

	public List<PersonalInformation> getCandidates() {
		return candidates;
	}

	public void setCandidates(List<PersonalInformation> candidates) {
		this.candidates = candidates;
	}
    
    

}
