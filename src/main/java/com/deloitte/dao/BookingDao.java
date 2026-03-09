
package com.deloitte.dao;

import java.time.LocalDate;
import java.util.List;

import com.deloitte.dto.BookingSummaryDto;
import com.deloitte.model.Booking;

public interface BookingDao {

	long createBooking(long userId, long flightId, LocalDate bookingDate, LocalDate journeyDate, int seats,
			double totalPrice, String status);

	int seatsBookedForFlightOnDate(long flightId, LocalDate journeyDate);

	Booking findById(long bookingId);

	void updateBookingStatusByBookingId(long bookingId, String status);

	List<BookingSummaryDto> findSummariesByUserId(long userId);

}
