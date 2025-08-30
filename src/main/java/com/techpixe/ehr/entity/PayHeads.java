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
////@Table(name = "pay_heads")
public class PayHeads {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long payHeadId;
    private String payHeadName;
    private String payHeadDescription;
    private String payHeadType;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_Id")
    @JsonBackReference
    private HR user;
	public long getPayHeadId() {
		return payHeadId;
	}
	public void setPayHeadId(long payHeadId) {
		this.payHeadId = payHeadId;
	}
	public String getPayHeadName() {
		return payHeadName;
	}
	public void setPayHeadName(String payHeadName) {
		this.payHeadName = payHeadName;
	}
	public String getPayHeadDescription() {
		return payHeadDescription;
	}
	public void setPayHeadDescription(String payHeadDescription) {
		this.payHeadDescription = payHeadDescription;
	}
	public String getPayHeadType() {
		return payHeadType;
	}
	public void setPayHeadType(String payHeadType) {
		this.payHeadType = payHeadType;
	}
	public HR getUser() {
		return user;
	}
	public void setUser(HR user) {
		this.user = user;
	}
    
    

}
