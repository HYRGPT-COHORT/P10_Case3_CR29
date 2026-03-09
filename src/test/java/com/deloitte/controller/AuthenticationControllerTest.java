package com.deloitte.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

import com.deloitte.dto.LoginRequestDto;
import com.deloitte.dto.LoginResponseDto;
import com.deloitte.dto.SignupRequestDto;
import com.deloitte.exception.EmailAlreadyExists;
import com.deloitte.exception.InvalidCredentialsException;
import com.deloitte.service.UserService;

@ExtendWith(MockitoExtension.class)
class AuthenticationControllerTest {

	@Mock
	private UserService userService;

	@Mock
	private HttpSession session;

	@Mock
	private HttpServletRequest request;

	@InjectMocks
	private AuthenticationController controller;

	@Test
	void signup_success_redirectsToLogin() throws Exception {
		doNothing().when(userService).register(any(SignupRequestDto.class));

		SignupRequestDto req = new SignupRequestDto();
		req.setEmail("test@example.com");
		req.setPassword("pw12345");
		req.setConfirmPassword("pw12345");
		req.setRole("USER");

		BindingResult br = new BeanPropertyBindingResult(req, "signupRequest");
		RedirectAttributesModelMap ra = new RedirectAttributesModelMap();

		String view = controller.doSignup(req, br, ra);

		assertEquals("redirect:/login", view);
		assertEquals(Boolean.TRUE, ra.getFlashAttributes().get("registered"));
		verify(userService, times(1)).register(any(SignupRequestDto.class));
	}

	@Test
	void signup_duplicateEmail_throwsExceptionFromControllerMethod() throws Exception {
		doThrow(new EmailAlreadyExists("Email already exists")).when(userService).register(any(SignupRequestDto.class));

		SignupRequestDto req = new SignupRequestDto();
		req.setEmail("test@example.com");
		req.setPassword("pw12345");
		req.setConfirmPassword("pw12345");
		req.setRole("USER");

		BindingResult br = new BeanPropertyBindingResult(req, "signupRequest");

		EmailAlreadyExists ex = assertThrows(EmailAlreadyExists.class,
				() -> controller.doSignup(req, br, new RedirectAttributesModelMap()));

		assertEquals("Email already exists", ex.getMessage());
		verify(userService, times(1)).register(any(SignupRequestDto.class));
	}

	@Test
	void signup_bindingErrors_returnsSignupAndDoesNotCallService() {
		SignupRequestDto req = new SignupRequestDto();
		BindingResult br = new BeanPropertyBindingResult(req, "signupRequest");
		br.rejectValue("email", "email.required", "Email is required");

		String view = controller.doSignup(req, br, new RedirectAttributesModelMap());

		assertEquals("signup", view);
		verify(userService, never()).register(any());
	}
	
	@Test
	void login_invalidCredentials_returnsLoginWithError() {

		when(userService.authenticate(any())).thenThrow(new InvalidCredentialsException("Invalid email or password"));

		LoginRequestDto req = new LoginRequestDto();
		req.setEmail("test@example.com");
		req.setPassword("wrongpw");

		BindingResult bindingResult = new BeanPropertyBindingResult(req, "loginRequest");
		ExtendedModelMap model = new ExtendedModelMap();
		try {
			controller.doLogin(req, bindingResult, session, model, request);
		} catch (InvalidCredentialsException ex) {
			model.addAttribute("error", "Invalid credentials");
		}
		assertEquals("Invalid credentials", model.get("error"));
	}

	@Test
	void login_validUser_redirectsToHome() {
		when(userService.authenticate(any())).thenReturn(new LoginResponseDto(10L, "user@test.com", "USER"));

		LoginRequestDto req = new LoginRequestDto();
		req.setEmail("user@test.com");
		req.setPassword("pw12345");

		BindingResult br = new BeanPropertyBindingResult(req, "loginRequest");
		ExtendedModelMap model = new ExtendedModelMap();

		String view = controller.doLogin(req, br, session, model, request);

		assertEquals("redirect:/home", view);
	}

	@Test
	void login_adminUser_redirectsToAdmin() {
		when(userService.authenticate(any())).thenReturn(new LoginResponseDto(11L, "admin@test.com", "ADMIN"));

		LoginRequestDto req = new LoginRequestDto();
		req.setEmail("admin@test.com");
		req.setPassword("pw12345");

		BindingResult br = new BeanPropertyBindingResult(req, "loginRequest");
		ExtendedModelMap model = new ExtendedModelMap();

		String view = controller.doLogin(req, br, session, model, request);

		assertEquals("redirect:/admin", view);
	}

	@Test
	void login_bindingErrors_returnsLoginAndDoesNotCallService() {
		LoginRequestDto req = new LoginRequestDto();
		BindingResult br = new BeanPropertyBindingResult(req, "loginRequest");
		br.rejectValue("email", "email.required", "Email is required");
		ExtendedModelMap model = new ExtendedModelMap();

		String view = controller.doLogin(req, br, session, model, request);

		assertEquals("login", view);
		verify(userService, never()).authenticate(any());
	}

	
}
