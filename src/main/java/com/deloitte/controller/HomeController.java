package com.deloitte.controller;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.deloitte.dto.SearchFlightDto;
import com.deloitte.exception.BusinessRuleException;
import com.deloitte.service.FlightService;

/**
 * Handles home page and flight search operations.
 */
@Controller
public class HomeController {

	private final FlightService flightService;

	@Autowired
	public HomeController(FlightService flightService) {
		super();
		this.flightService = flightService;
	}

	/**
	 * Displays home page with empty search form.
	 */
	@GetMapping({ "/", "/home" })
	public String home(Model model) {

		model.addAttribute("searchFlight", new SearchFlightDto());

		// Flights appear only after search
		model.addAttribute("flights", Collections.emptyList());

		return "home";
	}

	/**
	 * Handles flight search request.
	 */
	@PostMapping("/home")
	public String search(@ModelAttribute("searchFlight") SearchFlightDto form, BindingResult br, Model model) {

		String from = trimToEmpty(form.getFrom());
		String to = trimToEmpty(form.getTo());

		validateSearch(from, to, br);

		// If validation fails, return empty list
		model.addAttribute("flights", br.hasErrors() ? Collections.emptyList() : flightService.search(from, to));

		return "home";
	}

	/**
	 * Returns trimmed string or empty string if null.
	 */
	private String trimToEmpty(String s) {
		return s == null ? "" : s.trim();
	}

	/**
	 * Validates search input fields.
	 */
	private void validateSearch(String from, String to, BindingResult br) {

		if (from.isEmpty())
			br.rejectValue("from", "from.required", "From is required");

		if (to.isEmpty())
			br.rejectValue("to", "to.required", "To is required");

		// Business rule: source and destination cannot be same
		if (!from.isEmpty() && !to.isEmpty() && to.equalsIgnoreCase(from)) {
			throw new BusinessRuleException("Source and destination cannot be same");
		}
	}
}