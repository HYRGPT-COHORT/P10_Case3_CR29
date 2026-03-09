package com.deloitte.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.deloitte.dto.BookingDto;
import com.deloitte.dto.LoginResponseDto;
import com.deloitte.dto.PassengerDto;
import com.deloitte.exception.BusinessRuleException;
import com.deloitte.exception.SeatNotAvailableException;
import com.deloitte.model.Booking;
import com.deloitte.model.Flight;
import com.deloitte.service.BookingService;
import com.deloitte.service.UserService;
import com.deloitte.util.SessionKeys;

/**
 * Handles flight booking flow for authenticated users. Includes booking
 * creation, passenger entry, and confirmation.
 */
@Controller
public class BookingController {

	private final BookingService bookingService;

	private final UserService userService;

	@Autowired
	public BookingController(BookingService bookingService, UserService userService) {
		super();
		this.bookingService = bookingService;
		this.userService = userService;
	}

	/**
	 * Default booking DTO used for form binding.
	 */
	@ModelAttribute("bookingRequest")
	public BookingDto bookingRequest() {
		return new BookingDto();
	}

	/**
	 * Default passenger DTO used for form binding.
	 */
	@ModelAttribute("passengerRequest")
	public PassengerDto passengerRequest() {
		return new PassengerDto();
	}

	/**
	 * Handles seat availability errors during booking.
	 */
	@ExceptionHandler(SeatNotAvailableException.class)
	public String handleSeatNotAvailableException(Exception ex, HttpServletRequest request, Model model,
			RedirectAttributes redirectAttributes) {
		model.addAttribute("bookingRequest", new BookingDto());
		redirectAttributes.addFlashAttribute("error", ex.getMessage());

		return "redirect:/book/flight/{flightId}";
	}

	/**
	 * Displays booking page for a selected flight.
	 */
	@GetMapping("/book/flight/{flightId}")
	public String book(@PathVariable long flightId, HttpSession session, Model model,
			RedirectAttributes redirectAttributes) {

		LoginResponseDto user = getLoggedInUser(session);

		// Only logged-in non-admin users can book flights
		if (isUnauthenticatedOrAdmin(user)) {

			setNextUrlForBooking(session, flightId);

			redirectAttributes.addFlashAttribute("error", "Please login to book flights.");

			return "redirect:/login";
		}

		Flight flight = bookingService.getFlight(flightId);

		model.addAttribute("flight", flight);
		model.addAttribute("today", LocalDate.now().toString());
		model.addAttribute("bookingRequest", new BookingDto());

		return "booking";
	}

	/**
	 * Validates booking details and initializes passenger entry step.
	 */
	@PostMapping("/book/flight/{flightId}")
	public String doBook(@Valid @ModelAttribute("bookingRequest") BookingDto bookingDto, BindingResult br,
			@PathVariable long flightId, HttpSession session, Model model, RedirectAttributes redirectAttributes) {

		LoginResponseDto user = getLoggedInUser(session);

		if (isUnauthenticatedOrAdmin(user)) {

			setNextUrlForBooking(session, flightId);

			redirectAttributes.addFlashAttribute("error", "Please login to book flights.");

			return "redirect:/login";
		}

		Flight flight = bookingService.getFlight(flightId);

		if (br.hasErrors()) {
			model.addAttribute("flight", flight);
			model.addAttribute("today", LocalDate.now().toString());
			model.addAttribute("bookingRequest", bookingDto);
			return "booking";
		}

		// Extract flight departure time
		String rawTime = flight.getDepartureTime();
		String time = rawTime.trim();

		if (time.contains(" "))
			time = time.substring(time.lastIndexOf(' ') + 1).trim();

		LocalTime depTime = LocalTime.parse(time);

		LocalDateTime depDateTime = LocalDateTime.of(bookingDto.getJourneyDate(), depTime);

		// Booking must be done at least 2 hours before departure
		if (!depDateTime.isAfter(LocalDateTime.now().plusHours(2))) {
			throw new BusinessRuleException("Booking not allowed within 2 hours of departure.");
		}

		bookingService.assertSeatsAvailable(flightId, bookingDto);

		// Store temporary booking data in session
		session.setAttribute(SessionKeys.PENDING_FLIGHT_ID, flightId);
		session.setAttribute(SessionKeys.PENDING_BOOKING_DTO, bookingDto);
		session.setAttribute(SessionKeys.PENDING_PAX_LIST, new ArrayList<PassengerDto>());

		return "redirect:/passenger/add";
	}

	/**
	 * Displays passenger entry page for pending booking.
	 */
	@GetMapping("/passenger/add")
	public String addPassengerPage(HttpSession session, Model model) {

		LoginResponseDto user = getLoggedInUser(session);

		if (isUnauthenticatedOrAdmin(user)) {
			return "redirect:/login";
		}

		Long flightId = (Long) session.getAttribute(SessionKeys.PENDING_FLIGHT_ID);

		BookingDto bookingDto = (BookingDto) session.getAttribute(SessionKeys.PENDING_BOOKING_DTO);

		@SuppressWarnings("unchecked")
		List<PassengerDto> paxSoFar = (List<PassengerDto>) session.getAttribute(SessionKeys.PENDING_PAX_LIST);

		// If booking session data missing, redirect to safe page
		if (flightId == null || bookingDto == null || paxSoFar == null) {
			if (user.getRole().equalsIgnoreCase("admin"))
				return "redirect:/admin";
			else
				return "redirect:/home";
		}

		int seats = bookingDto.getPassengers();
		int addedCount = paxSoFar.size();
		int remainingCount = seats - addedCount;

		Booking bookingView = new Booking();
		bookingView.setJourneyDate(bookingDto.getJourneyDate());
		bookingView.setSeats(seats);

		model.addAttribute("booking", bookingView);
		model.addAttribute("addedCount", addedCount);
		model.addAttribute("remainingCount", remainingCount);
		model.addAttribute("passengerRequest", passengerRequest());

		return "add-passengers";
	}

	/**
	 * Adds a passenger to the current booking.
	 */
	@PostMapping("/passenger/add")
	public String addPassenger(@Valid @ModelAttribute("passengerRequest") PassengerDto passengerRequest,
			BindingResult br, HttpSession session) {

		LoginResponseDto user = getLoggedInUser(session);

		if (isUnauthenticatedOrAdmin(user)) {
			return "redirect:/login";
		}

		Long flightId = (Long) session.getAttribute(SessionKeys.PENDING_FLIGHT_ID);
		BookingDto bookingDto = (BookingDto) session.getAttribute(SessionKeys.PENDING_BOOKING_DTO);

		@SuppressWarnings("unchecked")
		List<PassengerDto> paxSoFar = (List<PassengerDto>) session.getAttribute(SessionKeys.PENDING_PAX_LIST);

		if (flightId == null || bookingDto == null || paxSoFar == null) {
			if (user.getRole().equalsIgnoreCase("admin"))
				return "redirect:/admin";
			else
				return "redirect:/home";
		}

		if (br.hasErrors()) {
			return "redirect:/passenger/add";
		}

		paxSoFar.add(passengerRequest);

		int seats = bookingDto.getPassengers();

		if (paxSoFar.size() < seats) {
			return "redirect:/passenger/add";
		}

		// Create final booking and tickets
		long realBookingId = bookingService.createConfirmedBookingAfterPassengers(user.getUserId(), flightId,
				bookingDto, paxSoFar);

		// Clear temporary session data
		session.removeAttribute(SessionKeys.PENDING_FLIGHT_ID);
		session.removeAttribute(SessionKeys.PENDING_BOOKING_DTO);

		return "redirect:/confirmation?bookingId=" + realBookingId;
	}

	/**
	 * Displays booking confirmation page.
	 */
	@GetMapping("/confirmation")
	public String confirmation(@RequestParam long bookingId, HttpSession session, Model model) {

		LoginResponseDto user = getLoggedInUser(session);

		if (isUnauthenticatedOrAdmin(user)) {
			return "redirect:/login";
		}

		model.addAttribute("booking", userService.getBooking(bookingId));
		model.addAttribute("tickets", userService.getTickets(bookingId));

		return "confirmation";
	}

	/**
	 * Returns logged-in user from session.
	 */
	private LoginResponseDto getLoggedInUser(HttpSession session) {
		return (LoginResponseDto) session.getAttribute(SessionKeys.LOGGED_IN_USER);
	}

	/**
	 * Checks if user is not logged in or is an admin.
	 */
	private boolean isUnauthenticatedOrAdmin(LoginResponseDto user) {
		return user == null || (user.getRole() != null && user.getRole().equalsIgnoreCase("admin"));
	}

	/**
	 * Stores booking URL to redirect after login.
	 */
	private void setNextUrlForBooking(HttpSession session, long flightId) {
		session.setAttribute(SessionKeys.NEXT_URL, "/book/flight/" + flightId);
	}
}