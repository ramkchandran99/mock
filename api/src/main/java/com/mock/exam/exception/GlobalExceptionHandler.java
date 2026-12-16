package com.mock.exam.exception;

import com.mock.exam.dto.ApiErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Centralized exception handler translating domain and security exceptions into structured JSON responses.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(UsernameAlreadyExistsException.class)
	public ResponseEntity<ApiErrorResponse> handleUsernameAlreadyExists(
		UsernameAlreadyExistsException ex,
		HttpServletRequest request
	) {
		return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage(), request);
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> handleResourceNotFound(
		ResourceNotFoundException ex,
		HttpServletRequest request
	) {
		return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
	}

	@ExceptionHandler(InvalidRequestException.class)
	public ResponseEntity<ApiErrorResponse> handleInvalidRequest(
		InvalidRequestException ex,
		HttpServletRequest request
	) {
		return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), request);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiErrorResponse> handleUnreadableBody(
		HttpMessageNotReadableException ex,
		HttpServletRequest request
	) {
		return buildErrorResponse(HttpStatus.BAD_REQUEST, "Malformed or missing request body", request);
	}

	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ApiErrorResponse> handleTypeMismatch(
		MethodArgumentTypeMismatchException ex,
		HttpServletRequest request
	) {
		return buildErrorResponse(
			HttpStatus.BAD_REQUEST,
			"Invalid value for parameter '" + ex.getName() + "'",
			request
		);
	}

	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<ApiErrorResponse> handleAuthenticationException(
		AuthenticationException ex,
		HttpServletRequest request
	) {
		return buildErrorResponse(HttpStatus.UNAUTHORIZED, "Invalid username or password", request);
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<ApiErrorResponse> handleAccessDenied(
		AccessDeniedException ex,
		HttpServletRequest request
	) {
		return buildErrorResponse(HttpStatus.FORBIDDEN, "Access denied", request);
	}

	private ResponseEntity<ApiErrorResponse> buildErrorResponse(
		HttpStatus status,
		String message,
		HttpServletRequest request
	) {
		ApiErrorResponse body = new ApiErrorResponse(
			Instant.now(),
			status.value(),
			status.getReasonPhrase(),
			message,
			request.getRequestURI()
		);
		return ResponseEntity.status(status).body(body);
	}
}
