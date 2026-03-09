package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.BookingDto;
import com.deloitte.dto.PassengerDto;
import com.deloitte.model.Flight;

public interface BookingService {

	Flight getFlight(long flightId);

	int assertSeatsAvailable(long flightId, BookingDto request);

	public long createConfirmedBookingAfterPassengers(long userId, long flightId, BookingDto bookingDto,
			List<PassengerDto> passengers);

	void cancelBooking(long bookingId);
}
