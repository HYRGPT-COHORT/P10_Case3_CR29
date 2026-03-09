package com.deloitte.dao;

import java.util.List;

import com.deloitte.dto.AddFlightDto;
import com.deloitte.dto.FlightReportRowDto;

public interface AdminDao {

	List<FlightReportRowDto> fetchUpcomingFlightReportRows();

	List<FlightReportRowDto> fetchCompletedFlightReportRows();

	int insertFlight(AddFlightDto form);
}
