package com.techpixe.ehr.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
//@Table(name = "add_pay_heads_to_employee")
public class AddPayHeadsToEmployee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String selectedPayHead;
	private String selectedPayHeadType;
	private Double payHeadAmount;
	private String empCode;
	private String empName;
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "empId")
	@JsonBackReference(value = "employee-payhead")
	private EmployeeTable employeeTable;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSelectedPayHead() {
		return selectedPayHead;
	}
	public void setSelectedPayHead(String selectedPayHead) {
		this.selectedPayHead = selectedPayHead;
	}
	public String getSelectedPayHeadType() {
		return selectedPayHeadType;
	}
	public void setSelectedPayHeadType(String selectedPayHeadType) {
		this.selectedPayHeadType = selectedPayHeadType;
	}
	public Double getPayHeadAmount() {
		return payHeadAmount;
	}
	public void setPayHeadAmount(Double payHeadAmount) {
		this.payHeadAmount = payHeadAmount;
	}
	public String getEmpCode() {
		return empCode;
	}
	public void setEmpCode(String empCode) {
		this.empCode = empCode;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public EmployeeTable getEmployeeTable() {
		return employeeTable;
	}
	public void setEmployeeTable(EmployeeTable employeeTable) {
		this.employeeTable = employeeTable;
	}
	
	

}
