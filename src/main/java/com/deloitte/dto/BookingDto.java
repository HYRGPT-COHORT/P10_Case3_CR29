package com.deloitte.dto;

import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.FutureOrPresent;
import java.time.LocalDate;

/**
 * Booking form DTO (Book Flight screen): - Journey Date (mandatory) - Number of
 * Passengers (mandatory, max 10)
 *
 * Note on date format: - If your JSP uses <input type="date">, keep ISO
 * (yyyy-MM-dd) as below. - If your JSP uses a text box like "mm/dd/yyyy",
 * change the pattern to "MM/dd/yyyy".
 */
public class BookingDto {

	@NotNull(message = "Journey date is required")
	@FutureOrPresent(message = "Journey date cannot be in the past")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) // expects yyyy-MM-dd from <input type="date">
	private LocalDate journeyDate;

	@NotNull(message = "Number of passengers is required")
	@Min(value = 1, message = "Minimum 1 passenger")
	@Max(value = 10, message = "Maximum 10 passengers allowed")
	private Integer passengers;

	private Long flightId;

	public LocalDate getJourneyDate() {
		return journeyDate;
	}

	public void setJourneyDate(LocalDate journeyDate) {
		this.journeyDate = journeyDate;
	}

	public Integer getPassengers() {
		return passengers;
	}

	public void setPassengers(Integer passengers) {
		this.passengers = passengers;
	}

	public Long getFlightId() {
		return flightId;
	}

	public void setFlightId(Long flightId) {
		this.flightId = flightId;
	}
}
