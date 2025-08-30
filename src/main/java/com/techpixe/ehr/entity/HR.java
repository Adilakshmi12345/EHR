package com.techpixe.ehr.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.techpixe.ehr.entity.Clients;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
//@Table(name = "hr")
public class HR {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long user_Id;


    private String companyName;
    private String authorizedCompanyName;
    private String address;

    @JsonIgnore
    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] logo;
    private boolean active;

    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "clients_id")
    private Clients clients;

    @JsonManagedReference
    @OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
    private List<SubscriptionPlan> subscriptionPlan = new ArrayList<>();

    @JsonIgnore
    @JsonManagedReference
    @OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
    private List<AddJobDetails> addJobDetails = new ArrayList<>();

    @JsonIgnore
    @JsonManagedReference
    @OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
    private List<PersonalInformation> personalInformation = new ArrayList<>();

    @JsonIgnore
    @JsonManagedReference(value = "user-employee")
    @OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
    private List<EmployeeTable> employeeTables = new ArrayList<>();

    @JsonIgnore
    @JsonManagedReference
    @OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
    private List<PayHeads> payHeads = new ArrayList<>();

    @JsonIgnore
    @JsonManagedReference
    @OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
    private List<Holiday> holiday = new ArrayList<>();

	public Long getUser_Id() {
		return user_Id;
	}

	public void setUser_Id(Long user_Id) {
		this.user_Id = user_Id;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getAuthorizedCompanyName() {
		return authorizedCompanyName;
	}

	public void setAuthorizedCompanyName(String authorizedCompanyName) {
		this.authorizedCompanyName = authorizedCompanyName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public byte[] getLogo() {
		return logo;
	}

	public void setLogo(byte[] logo) {
		this.logo = logo;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public Clients getClients() {
		return clients;
	}

	public void setClients(Clients clients) {
		this.clients = clients;
	}

	public List<SubscriptionPlan> getSubscriptionPlan() {
		return subscriptionPlan;
	}

	public void setSubscriptionPlan(List<SubscriptionPlan> subscriptionPlan) {
		this.subscriptionPlan = subscriptionPlan;
	}

	public List<AddJobDetails> getAddJobDetails() {
		return addJobDetails;
	}

	public void setAddJobDetails(List<AddJobDetails> addJobDetails) {
		this.addJobDetails = addJobDetails;
	}

	public List<PersonalInformation> getPersonalInformation() {
		return personalInformation;
	}

	public void setPersonalInformation(List<PersonalInformation> personalInformation) {
		this.personalInformation = personalInformation;
	}

	public List<EmployeeTable> getEmployeeTables() {
		return employeeTables;
	}

	public void setEmployeeTables(List<EmployeeTable> employeeTables) {
		this.employeeTables = employeeTables;
	}

	public List<PayHeads> getPayHeads() {
		return payHeads;
	}

	public void setPayHeads(List<PayHeads> payHeads) {
		this.payHeads = payHeads;
	}

	public List<Holiday> getHoliday() {
		return holiday;
	}

	public void setHoliday(List<Holiday> holiday) {
		this.holiday = holiday;
	}

	


}
