package com.deloitte.util;

public final class SessionKeys {
	private SessionKeys() {
	}

	public static final String LOGGED_IN_USER = "LOGGED_IN_USER";
	public static final String NEXT_URL = "NEXT_URL";

	// Pending booking flow (no DB booking until passengers complete)
	public static final String PENDING_TEMP_BOOKING_ID = "PENDING_TEMP_BOOKING_ID";
	public static final String PENDING_FLIGHT_ID = "PENDING_FLIGHT_ID";
	public static final String PENDING_BOOKING_DTO = "PENDING_BOOKING_DTO";
	public static final String PENDING_PAX_LIST = "PENDING_PAX_LIST";
}