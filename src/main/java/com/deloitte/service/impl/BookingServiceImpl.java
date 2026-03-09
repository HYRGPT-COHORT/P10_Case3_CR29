package com.deloitte.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.dao.BookingDao;
import com.deloitte.dao.FlightDao;
import com.deloitte.dao.TicketDao;
import com.deloitte.dto.BookingDto;
import com.deloitte.dto.PassengerDto;
import com.deloitte.exception.BusinessRuleException;
import com.deloitte.exception.ResourceNotFoundException;
import com.deloitte.exception.SeatNotAvailableException;
import com.deloitte.model.Booking;
import com.deloitte.model.Flight;
import com.deloitte.service.BookingService;

/**
 * Service implementation for booking related operations such as flight
 * retrieval, booking creation, booking listing and cancellation.
 */
@Service
public class BookingServiceImpl implements BookingService {

	private final FlightDao flightDao;

	private final BookingDao bookingDao;

	private final TicketDao ticketDao;

	@Autowired
	public BookingServiceImpl(FlightDao flightDao, BookingDao bookingDao, TicketDao ticketDao) {
		super();
		this.flightDao = flightDao;
		this.bookingDao = bookingDao;
		this.ticketDao = ticketDao;
	}

	/**
	 * Retrieves flight details by id.
	 *
	 * @param flightId flight identifier
	 * @return Flight object
	 */
	@Override
	public Flight getFlight(long flightId) {
		Flight flight = flightDao.findById(flightId);
		if (flight == null)
			throw new ResourceNotFoundException("Flight not found");
		return flight;
	}

	/**
	 * Checks whether seats are available for a flight on a given date.
	 *
	 * @param flightId flight identifier
	 * @param request  booking request details
	 */
	@Override
	public int assertSeatsAvailable(long flightId, BookingDto request) {

		Flight flight = getFlight(flightId);

		int seats = request.getPassengers();
		int alreadyBooked = bookingDao.seatsBookedForFlightOnDate(flightId, request.getJourneyDate());
		int available = flight.getCapacity() - alreadyBooked;

		// Throw exception if seats are not sufficient
		if (available < seats) {
			throw new SeatNotAvailableException("Not enough seats. Available: " + available);
		}
		return alreadyBooked;
	}

	/**
	 * Creates a confirmed booking and generates tickets for passengers.
	 *
	 * @param userId     user identifier
	 * @param flightId   flight identifier
	 * @param bookingDto booking request details
	 * @param passengers list of passenger details
	 * @return generated booking id
	 */

	@Override
	public long createConfirmedBookingAfterPassengers(long userId, long flightId, BookingDto bookingDto,
			List<PassengerDto> passengers) {

		int seats = bookingDto.getPassengers();

		// Ensure passenger count matches number of seats requested
		if (passengers == null || passengers.size() != seats) {
			throw new IllegalArgumentException("Passenger count must match seats");
		}

		Flight flight = getFlight(flightId);

		// Final seat availability check
		int alreadyBooked = assertSeatsAvailable(flightId, bookingDto);

		// Calculate total booking price
		double totalPrice = seats * flight.getPricePerSeat();

		long bookingId = bookingDao.createBooking(userId, flightId, LocalDate.now(), bookingDto.getJourneyDate(), seats,
				totalPrice, "CONFIRMED");

		// Generate tickets for each passenger
		int seatCounter = alreadyBooked;

		for (PassengerDto p : passengers) {
			String seatNo = "S" + (++seatCounter);

			ticketDao.createTicket(bookingId, p.getPassengerName(), p.getGender(), p.getAge(),
					bookingDto.getJourneyDate(), seatNo, "CONFIRMED");
		}

		return bookingId;
	}

	/**
	 * Cancels a booking and all associated tickets.
	 *
	 * @param bookingId booking identifier
	 */
	@Override

	public void cancelBooking(long bookingId) {

		Booking b = bookingDao.findById(bookingId);

		if (b == null)
			throw new ResourceNotFoundException("Booking not found.");

		// Prevent cancelling an already cancelled booking
		if ("CANCELLED".equalsIgnoreCase(b.getStatus())) {
			throw new BusinessRuleException("Booking is already cancelled.");
		}

		LocalDate today = LocalDate.now();
		LocalDate journey = b.getJourneyDate();

		// Booking cannot be cancelled on or after journey date
		if (!journey.isAfter(today)) {
			throw new BusinessRuleException("Cannot cancel on or after journey date.");
		}

		bookingDao.updateBookingStatusByBookingId(bookingId, "CANCELLED");
		ticketDao.updateTicketStatusByBookingId(bookingId, "CANCELLED");
	}
}