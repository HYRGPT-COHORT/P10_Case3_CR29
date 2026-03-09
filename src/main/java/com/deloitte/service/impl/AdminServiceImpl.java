package com.deloitte.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.deloitte.dao.AdminDao;
import com.deloitte.dto.AddFlightDto;
import com.deloitte.dto.FlightReportRowDto;
import com.deloitte.exception.BusinessRuleException;
import com.deloitte.service.AdminService;

/**
 * Service implementation for admin related operations.
 */
@Service
public class AdminServiceImpl implements AdminService {

	private final AdminDao adminDao;

	@Autowired
	public AdminServiceImpl(AdminDao adminDao) {
		super();
		this.adminDao = adminDao;
	}

	/**
	 * Retrieves report of upcoming flights.
	 *
	 * @return list of upcoming flight report rows
	 */
	@Override
	public List<FlightReportRowDto> getUpcomingFlightReport() {
		return adminDao.fetchUpcomingFlightReportRows();
	}

	/**
	 * Retrieves report of completed flights.
	 *
	 * @return list of completed flight report rows
	 */
	@Override
	public List<FlightReportRowDto> getCompletedFlightReport() {
		return adminDao.fetchCompletedFlightReportRows();
	}

	/**
	 * Adds a new flight after validating business rules.
	 *
	 * @param form DTO containing flight details
	 */
	@Override
	public void addFlight(AddFlightDto form) {

		// Business rule: source and destination should not be the same
		if (form.getSource() != null && form.getDestination() != null
				&& form.getSource().trim().equalsIgnoreCase(form.getDestination().trim())) {
			throw new BusinessRuleException("Source and destination cannot be same.");
		}

		try {
			// Insert flight into database
			adminDao.insertFlight(form);
		} catch (DataIntegrityViolationException ex) {
			// Handles duplicate flight number if UNIQUE constraint exists
			throw new BusinessRuleException("Flight number already exists.");
		}
	}
}