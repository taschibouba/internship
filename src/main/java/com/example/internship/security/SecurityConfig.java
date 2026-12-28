package com.example.internship.security;

import static org.springframework.security.config.Customizer.withDefaults;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth -> auth
				.requestMatchers("/css/**").permitAll()
				.requestMatchers("/admin/**").hasRole("ADMIN")
				// A teacher only opens their own pages
				.requestMatchers("/teacher/{teacherId}/**").access((user, request) -> new AuthorizationDecision(
						isTeacher(user.get(), request.getVariables().get("teacherId"))))
				.requestMatchers("/teacher").hasRole("TEACHER")
				// For the student screens and REST API
				.requestMatchers("/student/**", "/api/**").hasRole("STUDENT")
				.anyRequest().authenticated())
				.formLogin(withDefaults())
				.logout(withDefaults());
		return http.build();
	}

	private static boolean isTeacher(Authentication authentication, String teacherId) {
		return authentication.getPrincipal() instanceof AppUser user
				&& user.getAuthorities().stream().anyMatch(a -> "ROLE_TEACHER".equals(a.getAuthority()))
				&& String.valueOf(user.getId()).equals(teacherId);
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
