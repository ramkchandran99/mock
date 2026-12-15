package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Request payload for registering a new application user.
 */
@Schema(description = "User signup request payload")
public record SignupRequest(
	@Schema(description = "Unique username (3 to 100 characters)", example = "alice")
	String username,

	@Schema(description = "Raw password (6 to 100 characters)", example = "secret123")
	String password
) {
}
