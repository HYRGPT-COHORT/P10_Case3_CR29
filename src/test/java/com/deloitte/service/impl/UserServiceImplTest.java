package com.deloitte.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.deloitte.dao.UserDao;
import com.deloitte.dto.LoginRequestDto;
import com.deloitte.dto.LoginResponseDto;
import com.deloitte.dto.SignupRequestDto;
import com.deloitte.exception.EmailAlreadyExists;
import com.deloitte.exception.InvalidCredentialsException;
import com.deloitte.model.User;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

	@Mock
	private UserDao userDao;

	@Mock
	private PasswordEncoder passwordEncoder;

	@InjectMocks
	private UserServiceImpl userService;

	@Test
	void login_validCredentials_returnsLoginResponse() {
		LoginRequestDto req = new LoginRequestDto();
		req.setEmail("test@example.com");
		req.setPassword("pw12345");

		User user = new User();
		user.setUserId(101L);
		user.setEmail("test@example.com");
		user.setPassword("stored-hash");
		user.setRole("USER");

		when(userDao.findByEmail("test@example.com")).thenReturn(user);
		when(passwordEncoder.matches("pw12345", "stored-hash")).thenReturn(true);

		LoginResponseDto out = userService.authenticate(req);

		assertEquals(101L, out.getUserId());
		assertEquals("test@example.com", out.getEmail());
		assertEquals("USER", out.getRole());
	}

	@Test
	void login_invalidPassword_throwsInvalidCredentialsException() {
		LoginRequestDto req = new LoginRequestDto();
		req.setEmail("test@example.com");
		req.setPassword("wrongpw");

		User user = new User();
		user.setUserId(10L);
		user.setEmail("test@example.com");
		user.setPassword("stored-hash");
		user.setRole("USER");

		when(userDao.findByEmail("test@example.com")).thenReturn(user);
		when(passwordEncoder.matches("wrongpw", "stored-hash")).thenReturn(false);

		assertThrows(InvalidCredentialsException.class, () -> userService.authenticate(req));
	}

	@Test
	void login_unknownEmail_throwsInvalidCredentialsException() {
		LoginRequestDto req = new LoginRequestDto();
		req.setEmail("missing@example.com");
		req.setPassword("pw12345");

		when(userDao.findByEmail("missing@example.com")).thenReturn(null);

		assertThrows(InvalidCredentialsException.class, () -> userService.authenticate(req));
	}

	@Test
	void signup_validRequest_createsUserSuccessfully() {
	    SignupRequestDto req = new SignupRequestDto();
	    req.setEmail(" New@Example.com ");
	    req.setPassword("pw12345");
	    req.setConfirmPassword("pw12345");
	    req.setRole("USER");

	    when(userDao.existsByEmail("new@example.com")).thenReturn(false);
	    when(passwordEncoder.encode("pw12345")).thenReturn("encoded-pass");
	    when(userDao.insertUser("new@example.com", "encoded-pass", "USER")).thenReturn(55L);

	    userService.register(req);

	    verify(userDao).existsByEmail("new@example.com");
	    verify(passwordEncoder).encode("pw12345");
	    verify(userDao).insertUser("new@example.com", "encoded-pass", "USER");
	}

	@Test
	void signup_existingEmail_throwsEmailAlreadyExists() {
		SignupRequestDto req = new SignupRequestDto();
		req.setEmail("test@example.com");
		req.setPassword("pw12345");
		req.setConfirmPassword("pw12345");
		req.setRole("USER");

		when(userDao.existsByEmail("test@example.com")).thenReturn(true);

		assertThrows(EmailAlreadyExists.class, () -> userService.register(req));
		verify(passwordEncoder, never()).encode(any());
	}

}
