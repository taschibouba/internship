package com.example.internship.security;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.internship.repository.StudentRepository;
import com.example.internship.repository.TeacherRepository;

@Service
public class AccountService implements UserDetailsService {
	private static final Logger LOG = LoggerFactory.getLogger(AccountService.class);

	private final TeacherRepository teachers;
	private final StudentRepository students;
	private final String adminEmail;
	private final String adminHash;

	public AccountService(TeacherRepository teachers, StudentRepository students, PasswordEncoder encoder,
			@Value("${app.admin.email}") String adminEmail,
			@Value("${app.admin.password}") String adminPassword) {
		this.teachers = teachers;
		this.students = students;
		this.adminEmail = adminEmail;
		if (adminPassword.isBlank()) {
			adminPassword = UUID.randomUUID().toString();
			LOG.warn("ADMIN_PASSWORD is not set. Temporary admin password: {}", adminPassword);
		}
		this.adminHash = encoder.encode(adminPassword);
	}

	@Override
	public UserDetails loadUserByUsername(String email) {
		if (adminEmail.equalsIgnoreCase(email)) {
			return new AppUser(null, adminEmail, adminHash, "ADMIN");
		}
		var teacher = teachers.findByEmail(email).filter(t -> t.getPasswordHash() != null);
		if (teacher.isPresent()) {
			return new AppUser(teacher.get().getId(), email, teacher.get().getPasswordHash(), "TEACHER");
		}
		return students.findByEmail(email)
				.filter(s -> s.getPasswordHash() != null)
				.map(s -> new AppUser(s.getId(), email, s.getPasswordHash(), "STUDENT"))
				.orElseThrow(() -> new UsernameNotFoundException("Unknown account"));
	}
}
