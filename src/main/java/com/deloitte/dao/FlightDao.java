package com.deloitte.dao;

import java.util.List;

import com.deloitte.model.Flight;

public interface FlightDao {
	List<Flight> search(String source, String destination);

	public Flight findById(long flightId);
}