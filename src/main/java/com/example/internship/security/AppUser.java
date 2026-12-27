package com.example.internship.security;

import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;

// The logged-in user. The id is the Teacher or Student id (null for the admin).
public class AppUser extends User {
	private final Long id;

	public AppUser(Long id, String email, String passwordHash, String role) {
		super(email, passwordHash, AuthorityUtils.createAuthorityList("ROLE_" + role));
		this.id = id;
	}

	public Long getId() {
		return id;
	}
}
