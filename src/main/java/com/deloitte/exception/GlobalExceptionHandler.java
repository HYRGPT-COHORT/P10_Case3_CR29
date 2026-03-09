package com.deloitte.exception;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.deloitte.dto.SignupRequestDto;

/**
 * Global exception handler for the application. Handles different exceptions
 * and determines the appropriate response.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Returns a safe error message based on the exception. If the exception message
	 * is empty, a generic message is returned.
	 *
	 * @param ex the exception
	 * @return resolved error message
	 */
	private String resolveMessage(Exception ex) {
		return StringUtils.hasText(ex.getMessage()) ? ex.getMessage() : "Some error occurred. Try again.";
	}

	/**
	 * Handles common business and resource related exceptions. Redirects the user
	 * to the home page with an error message.
	 *
	 * @param ex                 the thrown exception
	 * @param redirectAttributes attributes used to pass flash messages after
	 *                           redirect
	 * @return redirect URL to the home page
	 */
	@ExceptionHandler({ BusinessRuleException.class, ResourceNotFoundException.class })
	public String handleBusinessRuleException(Exception ex, RedirectAttributes redirectAttributes) {

		redirectAttributes.addFlashAttribute("error", resolveMessage(ex));
		return "redirect:/home";
	}

	/**
	 * Handles access control related exceptions when a user tries to access a
	 * restricted resource.
	 *
	 * @param ex                 the access denied exception
	 * @param redirectAttributes flash attributes used to pass error messages
	 * @return redirect URL to home page
	 */
	@ExceptionHandler(AccessDeniedException.class)
	public String handleAccessDeniedException(AccessDeniedException ex, RedirectAttributes redirectAttributes) {

		redirectAttributes.addFlashAttribute("error_top", resolveMessage(ex));
		return "redirect:/home";
	}

	/**
	 * Handles signup-specific exceptions such as when the email already exists in
	 * the system.
	 *
	 * Re-renders the signup page while repopulating safe fields so the user does
	 * not need to re-enter them.
	 *
	 * @param ex      the exception thrown during signup
	 * @param request HTTP request used to retrieve submitted form values
	 * @param model   model used to pass data to the view
	 * @return signup page view name
	 */
	@ExceptionHandler(EmailAlreadyExists.class)
	public String handleSignupExceptions(EmailAlreadyExists ex, HttpServletRequest request, Model model) {

		SignupRequestDto dto = new SignupRequestDto();
		dto.setEmail(request.getParameter("email"));
		dto.setRole(request.getParameter("role"));

		model.addAttribute("signupRequest", dto);
		model.addAttribute("error", resolveMessage(ex));

		return "signup";
	}

	/**
	 * Handles invalid login attempts and redirects back to the login page with an
	 * error message.
	 *
	 * @param ex                 the exception thrown during login
	 * @param redirectAttributes flash attributes for passing the error message
	 * @return redirect URL to login page
	 */
	@ExceptionHandler(InvalidCredentialsException.class)
	public String handleLoginExceptions(Exception ex, RedirectAttributes redirectAttributes) {

		redirectAttributes.addFlashAttribute("error", resolveMessage(ex));
		return "redirect:/login";
	}

	/**
	 * Handles any unexpected exception in the application.
	 * 
	 * Invalidates the user session and shows a generic error page to avoid exposing
	 * internal details.
	 *
	 * @param ex      the exception that occurred
	 * @param model   model used to pass the error message to the view
	 * @param session current HTTP session
	 * @return error page view name
	 */
	@ExceptionHandler(Exception.class)
	public String handleUnexpectedException(Exception ex, Model model, HttpSession session) {

		if (session != null) {
			session.invalidate();
		}

		model.addAttribute("errorMessage", "An unexpected error occurred. Please login again or try later.");

		return "error-page";
	}
}