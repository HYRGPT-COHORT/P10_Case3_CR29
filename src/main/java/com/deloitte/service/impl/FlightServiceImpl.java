package com.deloitte.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.dao.FlightDao;
import com.deloitte.model.Flight;
import com.deloitte.service.FlightService;

/**
 * Service implementation for flight related operations.
 */
@Service
public class FlightServiceImpl implements FlightService {

	private final FlightDao flightDao;

	@Autowired
	public FlightServiceImpl(FlightDao flightDao) {
		super();
		this.flightDao = flightDao;
	}

	/**
	 * Searches flights based on source and destination.
	 *
	 * @param from source location
	 * @param to   destination location
	 * @return list of matching flights
	 */
	@Override
	public List<Flight> search(String from, String to) {
		// Delegates flight search operation to DAO layer
		return flightDao.search(from, to);
	}
}