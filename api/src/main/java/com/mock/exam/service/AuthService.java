package com.mock.exam.service;

import com.mock.exam.dto.AuthResponse;
import com.mock.exam.dto.SigninRequest;
import com.mock.exam.dto.SignupRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;

/**
 * Service contract for user registration, authentication, and session management.
 */
public interface AuthService {

	AuthResponse signup(SignupRequest request);

	AuthResponse signin(SigninRequest request, HttpServletRequest httpRequest, HttpServletResponse httpResponse);

	void signout(HttpServletRequest httpRequest, HttpServletResponse httpResponse);

	AuthResponse getCurrentUser(Authentication authentication);
}
