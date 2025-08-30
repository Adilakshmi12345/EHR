package com.techpixe.ehr.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
//@Table(name = "employee_table")
public class EmployeeTable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String empCode;
	private Date dob;
	private String gender;
	private String maritalStatus;
	private String nationality;
	private String address;
	private String city;
	private String state;
	private String country;
	private String identification;
	private String idNumber;
	private String employeeType;
	private LocalDate joiningDate;
	private String bloodGroup;
	private String designation;
	private String department;
	private Long panNo;
	private String bankName;
	private Long bankAccountNo;
	private String iFSCCode;
	private String pfAccountNo;
	private int totalDays;
	private int presentDays;
	private boolean active;
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] photograph;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "user_Id")
	@JsonBackReference(value = "user-employee")
	private HR user;

	@ManyToOne
	@JsonBackReference(value = "clients-employee")
	@JoinColumn(name = "clients_id")
	private Clients clients;

	@JsonIgnore
	@JsonManagedReference(value = "employee-payhead")
	@OneToMany(fetch = FetchType.EAGER, mappedBy = "employeeTable",cascade = CascadeType.ALL, orphanRemoval = true)
	private List<AddPayHeadsToEmployee> addPayHeadsToEmployee = new ArrayList<>();

	@JsonIgnore
	@JsonManagedReference(value = "employee-attendance")
	@OneToMany(mappedBy = "employeeTable", fetch = FetchType.EAGER,cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Attendance> attendance = new ArrayList<>();

	@JsonIgnore
	@JsonManagedReference(value = "employee-leave")
	@OneToMany(mappedBy = "employeeTable", fetch = FetchType.EAGER,cascade = CascadeType.ALL, orphanRemoval = true)
	private List<LeaveApprovalTable> leaveapprovalTable = new ArrayList<>();

	@JsonIgnore
	@JsonManagedReference(value = "employee-notification")
	@OneToMany(mappedBy = "employeeTable", fetch = FetchType.EAGER,cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Notification> notification = new ArrayList<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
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

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Long getPanNo() {
		return panNo;
	}

	public void setPanNo(Long panNo) {
		this.panNo = panNo;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public Long getBankAccountNo() {
		return bankAccountNo;
	}

	public void setBankAccountNo(Long bankAccountNo) {
		this.bankAccountNo = bankAccountNo;
	}

	public String getiFSCCode() {
		return iFSCCode;
	}

	public void setiFSCCode(String iFSCCode) {
		this.iFSCCode = iFSCCode;
	}

	public String getPfAccountNo() {
		return pfAccountNo;
	}

	public void setPfAccountNo(String pfAccountNo) {
		this.pfAccountNo = pfAccountNo;
	}

	public int getTotalDays() {
		return totalDays;
	}

	public void setTotalDays(int totalDays) {
		this.totalDays = totalDays;
	}

	public int getPresentDays() {
		return presentDays;
	}

	public void setPresentDays(int presentDays) {
		this.presentDays = presentDays;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public byte[] getPhotograph() {
		return photograph;
	}

	public void setPhotograph(byte[] photograph) {
		this.photograph = photograph;
	}

	public HR getUser() {
		return user;
	}

	public void setUser(HR user) {
		this.user = user;
	}

	public Clients getClients() {
		return clients;
	}

	public void setClients(Clients clients) {
		this.clients = clients;
	}

	public List<AddPayHeadsToEmployee> getAddPayHeadsToEmployee() {
		return addPayHeadsToEmployee;
	}

	public void setAddPayHeadsToEmployee(List<AddPayHeadsToEmployee> addPayHeadsToEmployee) {
		this.addPayHeadsToEmployee = addPayHeadsToEmployee;
	}

	public List<Attendance> getAttendance() {
		return attendance;
	}

	public void setAttendance(List<Attendance> attendance) {
		this.attendance = attendance;
	}

	public List<LeaveApprovalTable> getLeaveapprovalTable() {
		return leaveapprovalTable;
	}

	public void setLeaveapprovalTable(List<LeaveApprovalTable> leaveapprovalTable) {
		this.leaveapprovalTable = leaveapprovalTable;
	}

	public List<Notification> getNotification() {
		return notification;
	}

	public void setNotification(List<Notification> notification) {
		this.notification = notification;
	}

	public Object getIFSCCode() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setIFSCCode(String iFSCCode2) {
		// TODO Auto-generated method stub
		
	}

	

	

	
	
	
	
	

}
