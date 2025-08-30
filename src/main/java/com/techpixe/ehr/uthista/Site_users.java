package com.techpixe.ehr.uthista;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
//@Table(name = "site_users")

public class Site_users {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private long employeeId;
	private String employee_name;
	private String employee_designation;
	@Column(columnDefinition = "TIME")
	private Time clock_in;
	@Column(columnDefinition = "TIME")
	private Time clock_out;

	private String latittude;
	private String longitude;
	private String duration;

	private LocalDate date;
	private LocalDateTime createdAt;
	private String checkIn_address;
	private String checkOut_address;

	private boolean isAttendance;

	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] clock_out_employee_img;

	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] clock_in_employee_img;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(long employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployee_name() {
		return employee_name;
	}

	public void setEmployee_name(String employee_name) {
		this.employee_name = employee_name;
	}

	public String getEmployee_designation() {
		return employee_designation;
	}

	public void setEmployee_designation(String employee_designation) {
		this.employee_designation = employee_designation;
	}

	public Time getClock_in() {
		return clock_in;
	}

	public void setClock_in(Time clock_in) {
		this.clock_in = clock_in;
	}

	public Time getClock_out() {
		return clock_out;
	}

	public void setClock_out(Time clock_out) {
		this.clock_out = clock_out;
	}

	public String getLatittude() {
		return latittude;
	}

	public void setLatittude(String latittude) {
		this.latittude = latittude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public String getCheckIn_address() {
		return checkIn_address;
	}

	public void setCheckIn_address(String checkIn_address) {
		this.checkIn_address = checkIn_address;
	}

	public String getCheckOut_address() {
		return checkOut_address;
	}

	public void setCheckOut_address(String checkOut_address) {
		this.checkOut_address = checkOut_address;
	}

	public boolean isAttendance() {
		return isAttendance;
	}

	public void setAttendance(boolean isAttendance) {
		this.isAttendance = isAttendance;
	}

	public byte[] getClock_out_employee_img() {
		return clock_out_employee_img;
	}

	public void setClock_out_employee_img(byte[] clock_out_employee_img) {
		this.clock_out_employee_img = clock_out_employee_img;
	}

	public byte[] getClock_in_employee_img() {
		return clock_in_employee_img;
	}

	public void setClock_in_employee_img(byte[] clock_in_employee_img) {
		this.clock_in_employee_img = clock_in_employee_img;
	}

	

}
