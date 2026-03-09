package com.deloitte.dao;

import com.deloitte.model.User;

public interface UserDao {
	/**
	 * @return User if found, else null (no Optional).
	 */
	User findByEmail(String email);

	boolean existsByEmail(String email);

	long insertUser(String email, String passwordHash, String role);
}
