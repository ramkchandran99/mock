package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

/**
 * Standard error response body returned on API and security failures.
 */
@Schema(description = "Standard API error response")
public record ApiErrorResponse(
	@Schema(description = "Error timestamp")
	Instant timestamp,

	@Schema(description = "HTTP status code", example = "400")
	int status,

	@Schema(description = "HTTP status reason", example = "Bad Request")
	String error,

	@Schema(description = "Human-readable error description")
	String message,

	@Schema(description = "Request URI path", example = "/api/auth/signup")
	String path
) {
}
