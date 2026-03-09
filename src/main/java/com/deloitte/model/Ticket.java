package com.deloitte.model;

import java.time.LocalDate;

public class Ticket {
	private Long pnrNo;
	private String passengerName;
	private String gender;
	private Integer age;
	private LocalDate journeyDate;
	private String seatNo;
	private Long bookingId;
	private String status;

	public Ticket() {
	}

	public Ticket(Long pnrNo, String passengerName, String gender, Integer age, LocalDate journeyDate, String seatNo,
			Long bookingId, String status) {
		this.pnrNo = pnrNo;
		this.passengerName = passengerName;
		this.gender = gender;
		this.age = age;
		this.journeyDate = journeyDate;
		this.seatNo = seatNo;
		this.bookingId = bookingId;
		this.status = status;
	}

	public Long getPnrNo() {
		return pnrNo;
	}

	public void setPnrNo(Long pnrNo) {
		this.pnrNo = pnrNo;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public LocalDate getJourneyDate() {
		return journeyDate;
	}

	public void setJourneyDate(LocalDate journeyDate) {
		this.journeyDate = journeyDate;
	}

	public String getSeatNo() {
		return seatNo;
	}

	public void setSeatNo(String seatNo) {
		this.seatNo = seatNo;
	}

	public Long getBookingId() {
		return bookingId;
	}

	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}