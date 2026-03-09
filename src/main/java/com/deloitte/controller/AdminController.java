package com.deloitte.controller;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.deloitte.dto.AddFlightDto;
import com.deloitte.dto.LoginResponseDto;
import com.deloitte.exception.AccessDeniedException;
import com.deloitte.exception.BusinessRuleException;
import com.deloitte.service.AdminService;
import com.deloitte.util.SessionKeys;

/**
 * Controller responsible for **admin-only operations** such as:
 * <ul>
 * <li>Viewing admin dashboard</li>
 * <li>Viewing flight reports</li>
 * <li>Adding new flights</li>
 * </ul>
 *
 * <p>
 * All endpoints in this controller require: <b>1. Authentication</b> and <b>2.
 * ADMIN role authorization</b>.
 * </p>
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

	private final AdminService adminService;

	@Autowired
	public AdminController(AdminService adminService) {
		super();
		this.adminService = adminService;
	}

	/**
	 * Displays the admin dashboard page.
	 *
	 * @param session current HTTP session
	 * @param ra      redirect attributes for passing flash messages
	 * @return dashboard view if authorized, otherwise redirects to login
	 */
	@GetMapping()
	public String dashboard(HttpSession session, RedirectAttributes ra) {

		// Ensure user is logged in
		String redirect = requireLogin(session, ra);
		if (redirect != null)
			return redirect;

		// Ensure logged-in user has ADMIN role
		requireAdmin(session);

		return "admin";
	}

	/**
	 * Shows flight reports to the admin.
	 *
	 * <p>
	 * The page displays two tables:
	 * <ul>
	 * <li>Upcoming flights</li>
	 * <li>Completed flights</li>
	 * </ul>
	 * </p>
	 *
	 * @param session current HTTP session
	 * @param model   model used to send data to the view
	 * @param ra      redirect attributes for flash messages
	 * @return admin flight report page
	 */
	@GetMapping("/flights")
	public String viewFlights(HttpSession session, Model model, RedirectAttributes ra) {

		String redirect = requireLogin(session, ra);
		if (redirect != null)
			return redirect;

		requireAdmin(session);

		// Populate flight report tables
		model.addAttribute("upcomingRows", adminService.getUpcomingFlightReport());
		model.addAttribute("completedRows", adminService.getCompletedFlightReport());

		return "admin-flights";
	}

	/**
	 * Displays the form used by admins to add a new flight.
	 *
	 * @param session current HTTP session
	 * @param ra      redirect attributes
	 * @param model   model used to bind the form object
	 * @return add-flight form page
	 */
	@GetMapping("/flights/add")
	public String addFlightForm(HttpSession session, RedirectAttributes ra, Model model) {

		String redirect = requireLogin(session, ra);
		if (redirect != null)
			return redirect;

		requireAdmin(session);

		// Empty DTO used for form binding
		model.addAttribute("form", new AddFlightDto());

		return "admin-add-flights";
	}

	/**
	 * Handles submission of the add flight form.
	 *
	 * <p>
	 * Flow:
	 * <ul>
	 * <li>If validation fails → return to the same form</li>
	 * <li>If business rule fails → show error message</li>
	 * <li>If successful → redirect to admin dashboard</li>
	 * </ul>
	 * </p>
	 *
	 * @param session current HTTP session
	 * @param form    submitted flight form
	 * @param br      validation result
	 * @param ra      redirect attributes for flash messages
	 * @param model   model used to return error messages
	 * @return view name or redirect
	 */
	@PostMapping("/flights/add")
	public String addFlightSubmit(HttpSession session, @Valid @ModelAttribute("form") AddFlightDto form,
			BindingResult br, RedirectAttributes ra, Model model) {

		String redirect = requireLogin(session, ra);
		if (redirect != null)
			return redirect;

		requireAdmin(session);

		// Return to form if Bean Validation fails
		if (br.hasErrors()) {
			return "admin-add-flights";
		}

		try {
			adminService.addFlight(form);

			// Flash message survives redirect
			ra.addFlashAttribute("msg", "Flight added successfully");

			return "redirect:/admin";

		} catch (BusinessRuleException ex) {

			// Business validation errors are shown on the same page
			model.addAttribute("error", ex.getMessage());

			return "admin-add-flights";
		}
	}

	/**
	 * Checks whether a user is logged in.
	 *
	 * @param session current HTTP session
	 * @param ra      redirect attributes for passing error messages
	 * @return redirect string if unauthenticated, otherwise null
	 */
	private String requireLogin(HttpSession session, RedirectAttributes ra) {

		if (session.getAttribute(SessionKeys.LOGGED_IN_USER) == null) {

			ra.addFlashAttribute("error", "Authentication Required");

			return "redirect:/login";
		}

		return null;
	}

	/**
	 * Ensures the logged-in user has ADMIN privileges.
	 *
	 * @param session current HTTP session
	 * @throws AccessDeniedException if user is not an admin
	 */
	private void requireAdmin(HttpSession session) {

		LoginResponseDto loggedInUser = (LoginResponseDto) session.getAttribute(SessionKeys.LOGGED_IN_USER);

		// Defensive check in case authentication was skipped
		if (loggedInUser == null) {
			throw new AccessDeniedException("Authentication required");
		}

		if (!"ADMIN".equalsIgnoreCase(loggedInUser.getRole())) {
			throw new AccessDeniedException("Admin access required");
		}
	}
}