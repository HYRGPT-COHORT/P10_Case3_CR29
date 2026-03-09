package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.AddFlightDto;
import com.deloitte.dto.FlightReportRowDto;

public interface AdminService {
	public List<FlightReportRowDto> getUpcomingFlightReport();

	public List<FlightReportRowDto> getCompletedFlightReport();

	void addFlight(AddFlightDto form);
}
