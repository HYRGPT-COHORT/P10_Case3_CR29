package com.deloitte.dto;

public class LoginResponseDto {
	private long userId;
	private String email;
	private String role;

	public LoginResponseDto() {
	}

	public LoginResponseDto(long userId, String email, String role) {
		this.userId = userId;
		this.email = email;
		this.role = role;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}