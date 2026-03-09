package com.deloitte.dao;

import java.time.LocalDate;
import java.util.List;

import com.deloitte.model.Ticket;

public interface TicketDao {

	void createTicket(long bookingId, String passengerName, String gender, int age, LocalDate journeyDate,
			String seatNo, String status);

	List<Ticket> findByBookingId(long bookingId);

	void updateTicketStatusByBookingId(long bookingId, String status);
}
