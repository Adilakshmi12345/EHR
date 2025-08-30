package com.techpixe.ehr.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Setter
////@Table(name = "subscription_plan")
public class SubscriptionPlan {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long subscription_Id;

	@Column(nullable = false)
	private String planType; // Quarterly, Monthly, Yearly

	@Column(nullable = false)
	private double amount;

	@Column(nullable = true)
	private LocalDate startDate;

	@Column(nullable = true)
	private LocalDate endDate;

	@Column(length = 1000, nullable = true)
	private String description;

	@Column(length = 1000, nullable = true)
	private String additionalFeatures;

	private long totalResumes;

	private LocalDate createdAt;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "user_Id")
	@JsonBackReference
	private HR user;

	public Long getSubscription_Id() {
		return subscription_Id;
	}

	public void setSubscription_Id(Long subscription_Id) {
		this.subscription_Id = subscription_Id;
	}

	public String getPlanType() {
		return planType;
	}

	public void setPlanType(String planType) {
		this.planType = planType;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getAdditionalFeatures() {
		return additionalFeatures;
	}

	public void setAdditionalFeatures(String additionalFeatures) {
		this.additionalFeatures = additionalFeatures;
	}

	public long getTotalResumes() {
		return totalResumes;
	}

	public void setTotalResumes(long totalResumes) {
		this.totalResumes = totalResumes;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

	public HR getUser() {
		return user;
	}

	public void setUser(HR user) {
		this.user = user;
	}
	
	
	

}
