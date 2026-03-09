package com.deloitte.dto;

import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

public class AddFlightDto {
	@NotBlank(message = "Flight number is required")
	private String flightNumber;

	@NotBlank(message = "Source is required")
	private String source;

	@NotBlank(message = "Destination is required")
	private String destination;

	@NotBlank(message = "Departure time is required")
	@Pattern(regexp = "^([01]\\d|2[0-3]):[0-5]\\d$", message = "Departure time must be in HH:mm format")
	private String departureTime;

	@NotBlank(message = "Arrival time is required")
	@Pattern(regexp = "^([01]\\d|2[0-3]):[0-5]\\d$", message = "Arrival time must be in HH:mm format")
	private String arrivalTime;

	@NotNull(message = "Capacity is required")
	@Min(value = 1, message = "Capacity must be >= 1")
	private Integer capacity;

	@NotNull(message = "Price is required")
	@Min(value = 1, message = "Price must be >= 1")
	private Double pricePerSeat;

	@AssertTrue(message = "Source and destination cannot be the same")
	public boolean isSourceAndDestinationDifferent() {
		if (source == null || destination == null) {
			return true;
		}
		return !source.equalsIgnoreCase(destination);
	}

	public String getFlightNumber() {
		return flightNumber;
	}

	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public String getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(String departureTime) {
		this.departureTime = departureTime;
	}

	public String getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(String arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public Double getPricePerSeat() {
		return pricePerSeat;
	}

	public void setPricePerSeat(Double pricePerSeat) {
		this.pricePerSeat = pricePerSeat;
	}
}
