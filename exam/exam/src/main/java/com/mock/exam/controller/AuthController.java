package com.mock.exam.controller;

import com.mock.exam.dto.ApiErrorResponse;
import com.mock.exam.dto.AuthResponse;
import com.mock.exam.dto.SigninRequest;
import com.mock.exam.dto.SignupRequest;
import com.mock.exam.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing user signup, signin, signout, and current user endpoints.
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Signup, signin, signout, and session authentication APIs")
public class AuthController {

	private final AuthService authService;

	@Operation(summary = "Register a new user", description = "Creates a new user account with an encrypted password")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "User registered successfully"),
		@ApiResponse(
			responseCode = "400",
			description = "Invalid username or password format",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "409",
			description = "Username already exists",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@PostMapping("/signup")
	public ResponseEntity<AuthResponse> signup(@RequestBody SignupRequest request) {
		AuthResponse response = authService.signup(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@Operation(summary = "Sign in an existing user", description = "Authenticates credentials and establishes a persisted session")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "User signed in successfully"),
		@ApiResponse(
			responseCode = "400",
			description = "Missing username or password",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "401",
			description = "Invalid credentials",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@PostMapping("/signin")
	public ResponseEntity<AuthResponse> signin(
		@RequestBody SigninRequest request,
		HttpServletRequest httpRequest,
		HttpServletResponse httpResponse
	) {
		AuthResponse response = authService.signin(request, httpRequest, httpResponse);
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Sign out current user", description = "Invalidates the active session and clears security context")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Signed out successfully"),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@PostMapping("/signout")
	public ResponseEntity<Map<String, String>> signout(
		HttpServletRequest httpRequest,
		HttpServletResponse httpResponse
	) {
		authService.signout(httpRequest, httpResponse);
		return ResponseEntity.ok(Map.of("message", "Signed out successfully"));
	}

	@Operation(summary = "Get current authenticated user", description = "Returns profile details of the signed-in user")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Authenticated user retrieved"),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@GetMapping("/me")
	public ResponseEntity<AuthResponse> currentUser(Authentication authentication) {
		return ResponseEntity.ok(authService.getCurrentUser(authentication));
	}
}
