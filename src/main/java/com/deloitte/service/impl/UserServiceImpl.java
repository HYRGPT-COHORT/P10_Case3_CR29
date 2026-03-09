package com.deloitte.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.deloitte.dao.BookingDao;
import com.deloitte.dao.TicketDao;
import com.deloitte.dao.UserDao;
import com.deloitte.dto.BookingSummaryDto;
import com.deloitte.dto.LoginRequestDto;
import com.deloitte.dto.LoginResponseDto;
import com.deloitte.dto.SignupRequestDto;
import com.deloitte.exception.EmailAlreadyExists;
import com.deloitte.exception.InvalidCredentialsException;
import com.deloitte.exception.ResourceNotFoundException;
import com.deloitte.model.Booking;
import com.deloitte.model.Ticket;
import com.deloitte.model.User;
import com.deloitte.service.UserService;

/**
 * Service implementation for user related operations such as authentication,
 * registration and retrieving booking information.
 */
@Service
public class UserServiceImpl implements UserService {

	private final UserDao userDao;

	private final PasswordEncoder passwordEncoder;

	private final BookingDao bookingDao;

	private final TicketDao ticketDao;

	@Autowired
	public UserServiceImpl(UserDao userDao, PasswordEncoder passwordEncoder, BookingDao bookingDao,
			TicketDao ticketDao) {
		super();
		this.userDao = userDao;
		this.passwordEncoder = passwordEncoder;
		this.bookingDao = bookingDao;
		this.ticketDao = ticketDao;
	}

	/**
	 * Authenticates a user based on email and password.
	 *
	 * @param loginRequestDto login request containing email and password
	 * @return LoginResponseDto containing user details
	 */
	@Override
	public LoginResponseDto authenticate(LoginRequestDto loginRequestDto) {

		String email = loginRequestDto.getEmail();
		String rawPassword = loginRequestDto.getPassword();

		User u = userDao.findByEmail(email);

		// Validate user and password
		if (u == null || u.getPassword() == null || !passwordEncoder.matches(rawPassword, u.getPassword())) {
			throw new InvalidCredentialsException("Invalid email or password");
		}

		return new LoginResponseDto(u.getUserId(), u.getEmail(), u.getRole());
	}

	/**
	 * Registers a new user account.
	 *
	 * @param req signup request containing user details
	 */
	@Override
	public void register(SignupRequestDto req) {

		if (req == null)
			throw new IllegalArgumentException("Signup request is required");

		String email = normalizeEmail(req.getEmail());
		String password = req.getPassword();
		String role = req.getRole();

		// Check if email already exists
		if (userDao.existsByEmail(email)) {
			throw new EmailAlreadyExists("Email is already registered");
		}

		// Encode password before saving
		String passwordHash = passwordEncoder.encode(password);

		userDao.insertUser(email, passwordHash, role);
	}

	/**
	 * Retrieves all bookings made by a user.
	 *
	 * @param userId user identifier
	 * @return list of booking summaries
	 */
	@Override
	public List<BookingSummaryDto> getMyBookings(long userId) {

		List<BookingSummaryDto> list = bookingDao.findSummariesByUserId(userId);

		LocalDate today = LocalDate.now();

		// Determine if booking can be cancelled
		for (BookingSummaryDto b : list) {

			LocalDate journey = b.getJourneyDate().toLocalDate();

			boolean futureOnly = journey.isAfter(today);
			boolean notCancelled = !"CANCELLED".equalsIgnoreCase(b.getStatus());

			b.setCancellable(futureOnly && notCancelled);
		}

		return list;
	}

	/**
	 * Retrieves booking details by booking id.
	 *
	 * @param bookingId booking identifier
	 * @return Booking object
	 */
	@Override
	public Booking getBooking(long bookingId) {

		Booking b = bookingDao.findById(bookingId);

		if (b == null)
			throw new ResourceNotFoundException("Booking not found");

		return b;
	}

	/**
	 * Retrieves all tickets associated with a booking.
	 *
	 * @param bookingId booking identifier
	 * @return list of tickets
	 */
	@Override
	public List<Ticket> getTickets(long bookingId) {
		return ticketDao.findByBookingId(bookingId);
	}

	/**
	 * Normalizes email by trimming spaces and converting to lowercase.
	 *
	 * @param email input email
	 * @return normalized email
	 */
	private String normalizeEmail(String email) {
		return (email == null) ? null : email.trim().toLowerCase();
	}
}