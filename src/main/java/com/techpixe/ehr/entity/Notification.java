package com.techpixe.ehr.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" }) 
////@Table(name = "notification")
public class Notification {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String messageContent;

	private LocalDateTime timestamp;

	private String messageType;

	private Boolean readStatus;
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "sender_id")
	@JsonIgnoreProperties("sentNotifications")
	private HR sender;
	
//	
//	@JsonIgnore
//	@ManyToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "recipient_id")
//	@JsonBackReference(value = "employee-notification")
//	private EmployeeTable recipient;
	
	
	  @ManyToOne(fetch = FetchType.EAGER)
	    @JsonBackReference(value = "employee-notification")
	    @JoinColumn(name = "empId")
	    private EmployeeTable employeeTable;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMessageContent() {
		return messageContent;
	}

	public void setMessageContent(String messageContent) {
		this.messageContent = messageContent;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getMessageType() {
		return messageType;
	}

	public void setMessageType(String messageType) {
		this.messageType = messageType;
	}

	public Boolean getReadStatus() {
		return readStatus;
	}

	public void setReadStatus(Boolean readStatus) {
		this.readStatus = readStatus;
	}

	public HR getSender() {
		return sender;
	}

	public void setSender(HR sender) {
		this.sender = sender;
	}

	public EmployeeTable getEmployeeTable() {
		return employeeTable;
	}

	public void setEmployeeTable(EmployeeTable employeeTable) {
		this.employeeTable = employeeTable;
	}
	  
	  
}
