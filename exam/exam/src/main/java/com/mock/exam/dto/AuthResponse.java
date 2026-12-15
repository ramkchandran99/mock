package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

/**
 * Response payload returned by authentication endpoints without exposing sensitive credentials.
 */
@Schema(description = "Authentication response payload")
public record AuthResponse(
	@Schema(description = "Unique user ID", example = "1")
	Long id,

	@Schema(description = "Authenticated or registered username", example = "alice")
	String username,

	@Schema(description = "Operation status message", example = "User signed in successfully")
	String message,

	@Schema(description = "Record creation timestamp")
	Instant createdAt,

	@Schema(description = "Record last update timestamp")
	Instant updatedAt
) {
}
