package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.BookingSummaryDto;
import com.deloitte.dto.LoginRequestDto;
import com.deloitte.dto.LoginResponseDto;
import com.deloitte.dto.SignupRequestDto;
import com.deloitte.exception.EmailAlreadyExists;
import com.deloitte.model.Booking;
import com.deloitte.model.Ticket;

public interface UserService {
	LoginResponseDto authenticate(LoginRequestDto loginRequestDto);

	public void register(SignupRequestDto req) throws EmailAlreadyExists;

	List<BookingSummaryDto> getMyBookings(long userId);

	Booking getBooking(long bookingId);

	List<Ticket> getTickets(long bookingId);
}
