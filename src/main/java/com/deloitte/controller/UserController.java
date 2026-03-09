package com.deloitte.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.deloitte.dto.LoginResponseDto;
import com.deloitte.service.BookingService;
import com.deloitte.service.UserService;
import com.deloitte.util.SessionKeys;

/**
 * Handles user-specific operations like viewing bookings, viewing tickets, and
 * cancelling bookings.
 */
@Controller
public class UserController {

	private final BookingService bookingService;

	private final UserService userService;

	@Autowired
	public UserController(BookingService bookingService, UserService userService) {
		super();
		this.bookingService = bookingService;
		this.userService = userService;
	}

	/**
	 * Displays bookings for the logged-in user.
	 */
	@GetMapping("/my")
	public String myBookings(HttpSession session, Model model, RedirectAttributes redirectAttributes) {

		LoginResponseDto user = getLoggedInUser(session);

		// Only authenticated non-admin users can view bookings
		if (isUnauthenticatedOrAdmin(user)) {
			redirectAttributes.addFlashAttribute("error", "Login to view bookings");
			return "redirect:/login";
		}

		model.addAttribute("bookings", userService.getMyBookings(user.getUserId()));

		return "my-bookings";
	}

	/**
	 * Displays tickets for a specific booking.
	 */
	@GetMapping("/view-tickets")
	public String viewTickets(@RequestParam long bookingId, HttpSession session, Model model) {

		LoginResponseDto user = getLoggedInUser(session);

		if (isUnauthenticatedOrAdmin(user)) {
			return "redirect:/login";
		}

		model.addAttribute("booking", userService.getBooking(bookingId));
		model.addAttribute("tickets", userService.getTickets(bookingId));

		return "view-tickets";
	}

	/**
	 * Cancels a booking for the logged-in user.
	 */
	@PostMapping("/cancel")
	public String cancel(@RequestParam("bookingId") long bookingId, HttpSession session,
			RedirectAttributes redirectAttributes) {

		LoginResponseDto user = getLoggedInUser(session);

		if (isUnauthenticatedOrAdmin(user)) {
			redirectAttributes.addFlashAttribute("error", "Please Login");
			return "redirect:/login";
		}

		bookingService.cancelBooking(bookingId);

		return "redirect:/my";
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
}