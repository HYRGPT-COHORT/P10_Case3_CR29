package com.deloitte.dto;

import java.sql.Date;

public class FlightReportRowDto {
	private String flightNumber;
	private Date journeyDate;
	private int totalPassengers;
	private int totalBookings;
	private double totalRevenue;
	private int daysUntilJourney;

	public String getFlightNumber() {
		return flightNumber;
	}

	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}

	public Date getJourneyDate() {
		return journeyDate;
	}

	public void setJourneyDate(Date journeyDate) {
		this.journeyDate = journeyDate;
	}

	public int getTotalPassengers() {
		return totalPassengers;
	}

	public void setTotalPassengers(int totalPassengers) {
		this.totalPassengers = totalPassengers;
	}

	public int getTotalBookings() {
		return totalBookings;
	}

	public void setTotalBookings(int totalBookings) {
		this.totalBookings = totalBookings;
	}

	public double getTotalRevenue() {
		return totalRevenue;
	}

	public void setTotalRevenue(double totalRevenue) {
		this.totalRevenue = totalRevenue;
	}

	public int getDaysUntilJourney() {
		return daysUntilJourney;
	}

	public void setDaysUntilJourney(int daysUntilJourney) {
		this.daysUntilJourney = daysUntilJourney;
	}
}
