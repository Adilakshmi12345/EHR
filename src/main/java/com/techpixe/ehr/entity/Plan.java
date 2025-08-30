package com.techpixe.ehr.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
////@Table(name = "plan")
public class Plan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subscription_Id;
    private String planType;
    private double amount;
    @Column(length = 1000)
    private String discription;
    @Column(length = 1000)
    private String additionalFeatures;
    private Long totalResumes;
    //private Long totalImages;
    @JsonBackReference
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "clients_Id")
    private Clients clients;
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
	public String getDiscription() {
		return discription;
	}
	public void setDiscription(String discription) {
		this.discription = discription;
	}
	public String getAdditionalFeatures() {
		return additionalFeatures;
	}
	public void setAdditionalFeatures(String additionalFeatures) {
		this.additionalFeatures = additionalFeatures;
	}
	public Long getTotalResumes() {
		return totalResumes;
	}
	public void setTotalResumes(Long totalResumes) {
		this.totalResumes = totalResumes;
	}
	public Clients getClients() {
		return clients;
	}
	public void setClients(Clients clients) {
		this.clients = clients;
	}
    
    
    
    


}










