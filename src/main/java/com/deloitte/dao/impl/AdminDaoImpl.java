package com.deloitte.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.deloitte.dao.AdminDao;
import com.deloitte.dto.AddFlightDto;
import com.deloitte.dto.FlightReportRowDto;

/**
 * Implementation of AdminDao for admin related database operations.
 */
@Repository
public class AdminDaoImpl implements AdminDao {

	private final JdbcTemplate jdbcTemplate;

	@Autowired
	public AdminDaoImpl(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	@Value("${upcomingFlightSql}")
	private String upcomingFlightSql;

	@Value("${completedFlightSql}")
	private String completedFlightSql;

	@Value("${insertFlight}")
	private String insertFlight;

	/**
	 * Fetches report rows for upcoming flights.
	 *
	 * @return list of upcoming flight report rows
	 */
	@Override
	public List<FlightReportRowDto> fetchUpcomingFlightReportRows() {
		return fetchFlightReportRowsByDate(true);
	}

	/**
	 * Fetches report rows for completed flights.
	 *
	 * @return list of completed flight report rows
	 */
	@Override
	public List<FlightReportRowDto> fetchCompletedFlightReportRows() {
		return fetchFlightReportRowsByDate(false);
	}

	/**
	 * Fetches flight report rows based on whether flights are upcoming or
	 * completed.
	 *
	 * @param upcoming true for upcoming flights, false for completed flights
	 * @return list of flight report rows
	 */
	private List<FlightReportRowDto> fetchFlightReportRowsByDate(boolean upcoming) {

		String sql = upcoming ? upcomingFlightSql : completedFlightSql;
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(FlightReportRowDto.class));
	}

	/**
	 * Inserts a new flight into the database.
	 *
	 * @param form AddFlightDto containing flight details
	 * @return number of rows affected
	 */
	@Override
	public int insertFlight(AddFlightDto form) {

		return jdbcTemplate.update(insertFlight, form.getFlightNumber().trim(), form.getSource().trim(),
				form.getDestination().trim(), form.getDepartureTime().trim(), form.getArrivalTime().trim(),
				form.getCapacity(), form.getPricePerSeat());
	}
}