package com.techpixe.ehr.dto;

import com.techpixe.ehr.entity.AddPayHeadsToEmployee;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeePayHeadDTO {
    private String employeeFullName;
    private String companyName;
    private String authorizedCompanyName;
    private String address;
    private byte[] logo;
    private List<AddPayHeadsToEmployee> payHeads;
    // Add other fields as necessary
	public String getEmployeeFullName() {
		return employeeFullName;
	}
	public void setEmployeeFullName(String employeeFullName) {
		this.employeeFullName = employeeFullName;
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
	public List<AddPayHeadsToEmployee> getPayHeads() {
		return payHeads;
	}
	public void setPayHeads(List<AddPayHeadsToEmployee> payHeads) {
		this.payHeads = payHeads;
	}
    
    
}


