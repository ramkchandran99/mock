package com.mock.exam.service.impl;

import com.mock.exam.dto.AuthResponse;
import com.mock.exam.dto.SigninRequest;
import com.mock.exam.dto.SignupRequest;
import com.mock.exam.exception.InvalidRequestException;
import com.mock.exam.exception.UsernameAlreadyExistsException;
import com.mock.exam.model.AppUser;
import com.mock.exam.repository.AppUserRepository;
import com.mock.exam.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

/**
 * Default implementation of {@link AuthService} backed by JPA and Spring Session security context persistence.
 */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

	private static final int MIN_USERNAME_LENGTH = 3;
	private static final int MAX_USERNAME_LENGTH = 100;
	private static final int MIN_PASSWORD_LENGTH = 6;
	private static final int MAX_PASSWORD_LENGTH = 100;

	private final AppUserRepository appUserRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final SecurityContextRepository securityContextRepository;

	@Override
	@Transactional
	public AuthResponse signup(SignupRequest request) {
		if (request == null) {
			throw new InvalidRequestException("Signup request must not be null");
		}

		String username = normalizeAndValidateUsername(request.username());
		String password = validateSignupPassword(request.password());

		if (appUserRepository.existsByUsername(username)) {
			throw new UsernameAlreadyExistsException(username);
		}

		AppUser user = AppUser.builder()
			.username(username)
			.password(passwordEncoder.encode(password))
			.build();

		AppUser savedUser = appUserRepository.save(user);
		return toAuthResponse(savedUser, "User registered successfully");
	}

	@Override
	@Transactional(readOnly = true)
	public AuthResponse signin(
		SigninRequest request,
		HttpServletRequest httpRequest,
		HttpServletResponse httpResponse
	) {
		if (request == null) {
			throw new InvalidRequestException("Signin request must not be null");
		}

		String username = normalizeAndValidateNonBlank(request.username(), "Username must not be blank");
		String password = validateNonBlank(request.password(), "Password must not be blank");

		Authentication authentication = authenticationManager.authenticate(
			UsernamePasswordAuthenticationToken.unauthenticated(username, password)
		);

		SecurityContext context = SecurityContextHolder.createEmptyContext();
		context.setAuthentication(authentication);
		SecurityContextHolder.setContext(context);
		securityContextRepository.saveContext(context, httpRequest, httpResponse);

		AppUser user = appUserRepository.findByUsername(authentication.getName())
			.orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

		return toAuthResponse(user, "User signed in successfully");
	}

	@Override
	public void signout(HttpServletRequest httpRequest, HttpServletResponse httpResponse) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		new SecurityContextLogoutHandler().logout(httpRequest, httpResponse, authentication);
	}

	@Override
	@Transactional(readOnly = true)
	public AuthResponse getCurrentUser(Authentication authentication) {
		if (authentication == null || !authentication.isAuthenticated()) {
			throw new BadCredentialsException("User is not authenticated");
		}

		AppUser user = appUserRepository.findByUsername(authentication.getName())
			.orElseThrow(() -> new BadCredentialsException("Authenticated user not found"));

		return toAuthResponse(user, "Authenticated user retrieved");
	}

	private String normalizeAndValidateUsername(String rawUsername) {
		String username = normalizeAndValidateNonBlank(rawUsername, "Username must not be blank");
		if (username.length() < MIN_USERNAME_LENGTH || username.length() > MAX_USERNAME_LENGTH) {
			throw new InvalidRequestException(
				"Username must be between " + MIN_USERNAME_LENGTH + " and " + MAX_USERNAME_LENGTH + " characters"
			);
		}
		return username;
	}

	private String validateSignupPassword(String password) {
		String validated = validateNonBlank(password, "Password must not be blank");
		if (validated.length() < MIN_PASSWORD_LENGTH || validated.length() > MAX_PASSWORD_LENGTH) {
			throw new InvalidRequestException(
				"Password must be between " + MIN_PASSWORD_LENGTH + " and " + MAX_PASSWORD_LENGTH + " characters"
			);
		}
		return validated;
	}

	private String normalizeAndValidateNonBlank(String value, String errorMessage) {
		if (!StringUtils.hasText(value)) {
			throw new InvalidRequestException(errorMessage);
		}
		return value.trim();
	}

	private String validateNonBlank(String value, String errorMessage) {
		if (!StringUtils.hasText(value)) {
			throw new InvalidRequestException(errorMessage);
		}
		return value;
	}

	private AuthResponse toAuthResponse(AppUser user, String message) {
		return new AuthResponse(
			user.getId(),
			user.getUsername(),
			message,
			user.getCreatedAt(),
			user.getUpdatedAt()
		);
	}
}
