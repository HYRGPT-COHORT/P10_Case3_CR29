package com.deloitte.dao.impl;

import java.sql.PreparedStatement;
import java.sql.Statement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.deloitte.dao.UserDao;
import com.deloitte.model.User;

/**
 * DAO implementation for user related database operations.
 */
@Repository
public class UserDaoImpl implements UserDao {

	private final JdbcTemplate jdbcTemplate;

	@Autowired
	public UserDaoImpl(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	@Value("${findByEmail}")
	private String findByEmail;

	@Value("${existsByEmail}")
	private String existsByEmail;

	@Value("${insertUser}")
	private String insertUser;

	/**
	 * Finds a user by email.
	 *
	 * @param email user email
	 * @return User object if found, otherwise null
	 */
	@Override
	public User findByEmail(String email) {
		try {
			return jdbcTemplate.queryForObject(findByEmail, new BeanPropertyRowMapper<>(User.class), email);
		} catch (org.springframework.dao.EmptyResultDataAccessException ex) {
			return null;
		}
	}

	/**
	 * Checks whether a user exists with the given email.
	 *
	 * @param email user email
	 * @return true if user exists, otherwise false
	 */
	@Override
	public boolean existsByEmail(String email) {

		Integer count = jdbcTemplate.queryForObject(existsByEmail, Integer.class, email);
		return count != null && count > 0;
	}

	/**
	 * Inserts a new user into the database.
	 *
	 * @param email        user email
	 * @param passwordHash hashed password
	 * @param role         user role
	 * @return generated user id
	 */
	@Override
	public long insertUser(String email, String passwordHash, String role) {
		KeyHolder keyHolder = new GeneratedKeyHolder();

		jdbcTemplate.update(connection -> {
			PreparedStatement ps = connection.prepareStatement(insertUser, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, email);
			ps.setString(2, passwordHash);
			ps.setString(3, role);
			return ps;
		}, keyHolder);

		Number key = keyHolder.getKey();
		if (key == null)
			throw new IllegalStateException("Failed to generate user_id");
		return key.longValue();
	}
}