package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Request payload for authenticating an existing application user.
 */
@Schema(description = "User signin request payload")
public record SigninRequest(
	@Schema(description = "Registered username", example = "alice")
	String username,

	@Schema(description = "User password", example = "secret123")
	String password
) {
}
