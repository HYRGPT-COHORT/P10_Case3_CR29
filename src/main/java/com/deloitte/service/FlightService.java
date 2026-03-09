package com.deloitte.service;

import java.util.List;

import com.deloitte.model.Flight;

public interface FlightService {
	List<Flight> search(String from, String to);
}