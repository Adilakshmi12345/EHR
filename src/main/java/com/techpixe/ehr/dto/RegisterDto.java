package com.techpixe.ehr.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.sql.Date;
import java.time.LocalDate;

@Data
public class RegisterDto {
    //ClientTable
    @JsonIgnore
    private Long id;
    private String fullName;
    private String email;
    private Long mobileNumber;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private LocalDate createdAt;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String role;
    //HR Table
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String companyName;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String authorizedCompanyName;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String address;

    //Employee Table
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String empCode;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Date dob;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String gender;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String maritalStatus;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String nationality;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String city;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String state;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String country;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String emailId;
   // @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
  //  private Long contactNo;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String identification;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String idNumber;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String employeeType;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private LocalDate joiningDate;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String bloodGroup;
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
	public String getEmpCode() {
		return empCode;
	}
	public void setEmpCode(String empCode) {
		this.empCode = empCode;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getMaritalStatus() {
		return maritalStatus;
	}
	public void setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getIdentification() {
		return identification;
	}
	public void setIdentification(String identification) {
		this.identification = identification;
	}
	public String getIdNumber() {
		return idNumber;
	}
	public void setIdNumber(String idNumber) {
		this.idNumber = idNumber;
	}
	public String getEmployeeType() {
		return employeeType;
	}
	public void setEmployeeType(String employeeType) {
		this.employeeType = employeeType;
	}
	public LocalDate getJoiningDate() {
		return joiningDate;
	}
	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}
	public String getBloodGroup() {
		return bloodGroup;
	}
	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	public RegisterDto(Long id, String fullName, String email, Long mobileNumber, String password, LocalDate createdAt,
			String role, String companyName, String authorizedCompanyName, String address, String empCode, Date dob,
			String gender, String maritalStatus, String nationality, String city, String state, String country,
			String emailId, String identification, String idNumber, String employeeType, LocalDate joiningDate,
			String bloodGroup) {
		super();
		this.id = id;
		this.fullName = fullName;
		this.email = email;
		this.mobileNumber = mobileNumber;
		this.password = password;
		this.createdAt = createdAt;
		this.role = role;
		this.companyName = companyName;
		this.authorizedCompanyName = authorizedCompanyName;
		this.address = address;
		this.empCode = empCode;
		this.dob = dob;
		this.gender = gender;
		this.maritalStatus = maritalStatus;
		this.nationality = nationality;
		this.city = city;
		this.state = state;
		this.country = country;
		this.emailId = emailId;
		this.identification = identification;
		this.idNumber = idNumber;
		this.employeeType = employeeType;
		this.joiningDate = joiningDate;
		this.bloodGroup = bloodGroup;
	}
	public RegisterDto() {
		super();
	}
	
	
	
	
    
    


}
