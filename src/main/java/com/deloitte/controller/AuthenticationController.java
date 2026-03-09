package com.deloitte.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.deloitte.dto.LoginRequestDto;
import com.deloitte.dto.LoginResponseDto;
import com.deloitte.dto.SignupRequestDto;
import com.deloitte.service.UserService;
import com.deloitte.util.SessionKeys;

/**
 * Handles authentication operations like login, logout and signup. Stores
 * authenticated user in session using {@link SessionKeys#LOGGED_IN_USER}.
 */
@Controller
public class AuthenticationController {

	private final UserService userService;

	@Autowired
	public AuthenticationController(UserService userService) {
		super();
		this.userService = userService;
	}

	/**
	 * Displays the login page.
	 */
	@GetMapping("/login")
	public String login(HttpSession session, Model model) {

		// Provide empty login form object
		model.addAttribute("loginRequest", new LoginRequestDto());
		return "login";
	}

	/**
	 * Authenticates the user and creates a session.
	 */
	@PostMapping("/login")
	public String doLogin(@Valid @ModelAttribute("loginRequest") LoginRequestDto loginRequestDto,
			BindingResult bindingResult, HttpSession session, Model model, HttpServletRequest request) {

		// If validation fails, return to login page
		if (bindingResult.hasErrors()) {
			model.addAttribute("loginRequest", loginRequestDto);
			return "login";
		}

		// Authenticate user
		LoginResponseDto user = userService.authenticate(loginRequestDto);

		// Store logged-in user in session
		session.setAttribute(SessionKeys.LOGGED_IN_USER, user);

		// Retrieve stored next URL (if any)
		String next = (String) session.getAttribute(SessionKeys.NEXT_URL);
		session.removeAttribute(SessionKeys.NEXT_URL);

		// Admins always go to admin dashboard
		if (isRole(user, "admin")) {
			return "redirect:/admin";
		}

		// Redirect to previously requested page
		if (next != null) {
			return "redirect:" + next;
		}

		return "redirect:/home";
	}

	/**
	 * Logs the user out by invalidating the session.
	 */
	@GetMapping("/logout")
	public String logout(HttpSession session) {

		if (session != null) {
			session.invalidate();
		}

		return "redirect:/home";
	}

	/**
	 * Displays signup form if user is not logged in.
	 */
	@GetMapping("/signup")
	public String signupForm(Model model, HttpSession session) {

		LoginResponseDto user = getLoggedInUser(session);

		// Redirect logged-in users to their landing page
		if (user != null && isRole(user, "admin"))
			return "redirect:/admin";

		if (user != null && isRole(user, "user"))
			return "redirect:/home";

		// Add form object if not already present
		if (!model.containsAttribute("signupRequest")) {
			model.addAttribute("signupRequest", new SignupRequestDto());
		}

		return "signup";
	}

	/**
	 * Registers a new user.
	 */
	@PostMapping("/signup")
	public String doSignup(@Valid @ModelAttribute("signupRequest") SignupRequestDto signupRequest,
			BindingResult bindingResult, RedirectAttributes redirectAttributes) {

		// Return to form if validation fails
		if (bindingResult.hasErrors()) {
			return "signup";
		}

		userService.register(signupRequest);

		// Show success message on login page
		redirectAttributes.addFlashAttribute("registered", true);

		return "redirect:/login";
	}

	// =========================
	// Helper methods
	// =========================

	/**
	 * Returns logged-in user from session.
	 */
	private LoginResponseDto getLoggedInUser(HttpSession session) {
		return (LoginResponseDto) session.getAttribute(SessionKeys.LOGGED_IN_USER);
	}

	/**
	 * Checks if user has a given role.
	 */
	private boolean isRole(LoginResponseDto user, String role) {
		return user != null && user.getRole() != null && user.getRole().equalsIgnoreCase(role);
	}

}