package com.example.internship.web;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

// Gives every page the role of the logged-in user, for the menu
@ControllerAdvice
public class CurrentUserAdvice {

	@ModelAttribute("role")
	public String role(Authentication authentication) {
		return authentication == null ? "" : authentication.getAuthorities().stream()
				.map(a -> a.getAuthority())
				.filter(a -> a.startsWith("ROLE_"))
				.findFirst()
				.orElse("");
	}
}
