package com.deloitte.dao.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.deloitte.dao.TicketDao;
import com.deloitte.model.Ticket;

/**
 * DAO implementation for ticket related database operations.
 */
@Repository
public class TicketDaoImpl implements TicketDao {

	private final JdbcTemplate jdbcTemplate;

	@Autowired
	public TicketDaoImpl(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	@Value("${createTicket}")
	private String createTicket;

	@Value("${findByBookingId}")
	private String findByBookingId;

	@Value("${updateTicketStatusByBookingId}")
	private String updateTicketStatusByBookingId;

	/**
	 * Creates a ticket for a passenger under a booking.
	 *
	 * @param bookingId     booking identifier
	 * @param passengerName name of the passenger
	 * @param gender        passenger gender
	 * @param age           passenger age
	 * @param journeyDate   date of journey
	 * @param seatNo        seat number assigned
	 * @param status        ticket status
	 */
	@Override
	public void createTicket(long bookingId, String passengerName, String gender, int age, LocalDate journeyDate,
			String seatNo, String status) {

		jdbcTemplate.update(createTicket, passengerName, gender, age, java.sql.Date.valueOf(journeyDate), seatNo,
				bookingId, status);
	}

	/**
	 * Retrieves all tickets for a given booking.
	 *
	 * @param bookingId booking identifier
	 * @return list of tickets
	 */
	@Override
	public List<Ticket> findByBookingId(long bookingId) {
		return jdbcTemplate.query(findByBookingId, new BeanPropertyRowMapper<>(Ticket.class), bookingId);
	}

	/**
	 * Updates ticket status for all tickets under a booking.
	 *
	 * @param bookingId booking identifier
	 * @param status    new ticket status
	 */
	@Override
	public void updateTicketStatusByBookingId(long bookingId, String status) {
		jdbcTemplate.update(updateTicketStatusByBookingId, status, bookingId);
	}
}