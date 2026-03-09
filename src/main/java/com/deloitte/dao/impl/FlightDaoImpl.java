package com.deloitte.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.deloitte.dao.FlightDao;
import com.deloitte.model.Flight;

/**
 * DAO implementation for flight related database operations.
 */
@Repository
public class FlightDaoImpl implements FlightDao {

	@Value("${searchFlights}")
	private String searchFlights;

	@Value("${findByFlightId}")
	private String findByFlightId;

	private final JdbcTemplate jdbcTemplate;

	@Autowired
	public FlightDaoImpl(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	/**
	 * Searches flights based on source and destination.
	 *
	 * @param source      source location
	 * @param destination destination location
	 * @return list of matching flights
	 */
	@Override
	public List<Flight> search(String source, String destination) {
		return jdbcTemplate.query(searchFlights, new BeanPropertyRowMapper<>(Flight.class), source, destination);
	}

	/**
	 * Finds a flight by its id.
	 *
	 * @param flightId flight identifier
	 * @return Flight object if found, otherwise null
	 */
	@Override
	public Flight findById(long flightId) {
		try {
			return jdbcTemplate.queryForObject(findByFlightId, new BeanPropertyRowMapper<>(Flight.class), flightId);
		} catch (EmptyResultDataAccessException ex) {
			return null;
		}
	}

}