package com.deloitte.dao.impl;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.deloitte.dao.BookingDao;
import com.deloitte.dto.BookingSummaryDto;
import com.deloitte.model.Booking;

/**
 * DAO implementation for booking related database operations.
 */
@Repository
public class BookingDaoImpl implements BookingDao {

	private final JdbcTemplate jdbcTemplate;

	@Autowired
	public BookingDaoImpl(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	@Value("${createBooking}")
	private String createBooking;

	@Value("${seatsBookedOnDate}")
	private String seatsBookedOnDate;

	@Value("${findBookingByBookingId}")
	private String findBookingByBookingId;

	@Value("${updateBookingStatusByBookingId}")
	private String updateBookingStatusByBookingId;

	@Value("${findBookingSummariesByUserId}")
	private String findBookingSummariesByUserId;

	/**
	 * Creates a new booking in the database.
	 *
	 * @param userId      id of the user making the booking
	 * @param flightId    id of the flight being booked
	 * @param bookingDate date when booking is made
	 * @param journeyDate date of the journey
	 * @param seats       number of seats booked
	 * @param totalPrice  total price of the booking
	 * @param status      booking status
	 * @return generated booking id
	 */
	@Override
	public long createBooking(long userId, long flightId, LocalDate bookingDate, LocalDate journeyDate, int seats,
			double totalPrice, String status) {

		KeyHolder kh = new GeneratedKeyHolder();

		jdbcTemplate.update(con -> {
			PreparedStatement ps = con.prepareStatement(createBooking, Statement.RETURN_GENERATED_KEYS);
			ps.setDate(1, java.sql.Date.valueOf(bookingDate));
			ps.setDate(2, java.sql.Date.valueOf(journeyDate));
			ps.setInt(3, seats);
			ps.setDouble(4, totalPrice);
			ps.setString(5, status);
			ps.setLong(6, flightId);
			ps.setLong(7, userId);
			return ps;
		}, kh);

		Number key = kh.getKey();
		if (key == null)
			throw new IllegalStateException("Failed to create booking");
		return key.longValue();
	}

	/**
	 * Returns number of seats booked for a flight on a given date.
	 *
	 * @param flightId    id of the flight
	 * @param journeyDate journey date
	 * @return number of seats already booked
	 */
	@Override
	public int seatsBookedForFlightOnDate(long flightId, LocalDate journeyDate) {
		Integer sum = jdbcTemplate.queryForObject(seatsBookedOnDate, Integer.class, flightId,
				java.sql.Date.valueOf(journeyDate));
		return (sum == null) ? 0 : sum;
	}

	/**
	 * Finds booking by booking id.
	 *
	 * @param bookingId booking identifier
	 * @return Booking object if found, otherwise null
	 */
	@Override
	public Booking findById(long bookingId) {
		List<Booking> list = jdbcTemplate.query(findBookingByBookingId, (rs, rowNum) -> map(rs), bookingId);
		return list.isEmpty() ? null : list.get(0);
	}

	/**
	 * Updates booking status.
	 *
	 * @param bookingId booking identifier
	 * @param status    new booking status
	 */
	@Override
	public void updateBookingStatusByBookingId(long bookingId, String status) {
		jdbcTemplate.update(updateBookingStatusByBookingId, status, bookingId);
	}

	/**
	 * Maps ResultSet to Booking.
	 *
	 * @param rs result set from query
	 * @return mapped Booking object
	 * @throws java.sql.SQLException if mapping fails
	 */
	private Booking map(java.sql.ResultSet rs) throws java.sql.SQLException {
		Booking b = new Booking();
		b.setBookingId(rs.getLong("booking_id"));
		b.setBookingDate(rs.getDate("booking_date").toLocalDate());
		b.setJourneyDate(rs.getDate("journey_date").toLocalDate());
		b.setSeats(rs.getInt("seats"));
		b.setTotalPrice(rs.getDouble("total_price"));
		b.setStatus(rs.getString("status"));
		b.setFlightId(rs.getLong("flight_id"));
		b.setUserId(rs.getLong("user_id"));
		return b;
	}

	/**
	 * Returns booking summaries for a user.
	 *
	 * @param userId user identifier
	 * @return list of booking summaries
	 */
	@Override
	public List<BookingSummaryDto> findSummariesByUserId(long userId) {
		return jdbcTemplate.query(findBookingSummariesByUserId, new BeanPropertyRowMapper<>(BookingSummaryDto.class),
				userId);
	}

}