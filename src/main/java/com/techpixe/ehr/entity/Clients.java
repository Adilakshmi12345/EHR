package com.techpixe.ehr.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
//@Table(name = "clients")
public class Clients {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String fullName;
	@Column(nullable = false, unique = true)
	private String email;
	@Column(nullable = false, unique = true)
	private Long mobileNumber;
	@JsonIgnore
	private String password;
	@JsonIgnore
	private LocalDate createdAt;
	private String role;

	@JsonIgnore
	@JsonManagedReference
	@OneToMany(mappedBy = "clients", fetch = FetchType.EAGER)
	private List<HR> hrList = new ArrayList<>();

	@JsonIgnore
	@JsonManagedReference(value = "clients-employee")
	@OneToMany(mappedBy = "clients", fetch = FetchType.EAGER)
	private List<EmployeeTable> employeeTableList = new ArrayList<>();

	@JsonIgnore
	@JsonManagedReference
	@OneToMany(mappedBy = "clients", fetch = FetchType.EAGER)
	private List<Plan> plans = new ArrayList<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public List<HR> getHrList() {
		return hrList;
	}

	public void setHrList(List<HR> hrList) {
		this.hrList = hrList;
	}

	public List<EmployeeTable> getEmployeeTableList() {
		return employeeTableList;
	}

	public void setEmployeeTableList(List<EmployeeTable> employeeTableList) {
		this.employeeTableList = employeeTableList;
	}

	public List<Plan> getPlans() {
		return plans;
	}

	public void setPlans(List<Plan> plans) {
		this.plans = plans;
	}
	
	
	
}
