package com.mock.exam.security;

import com.mock.exam.dto.ApiErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

/**
 * Writes structured JSON error responses for servlet-level security handlers.
 */
@Component
@RequiredArgsConstructor
public class SecurityResponseWriter {

	private final ObjectMapper objectMapper;

	public void writeError(
		HttpServletRequest request,
		HttpServletResponse response,
		HttpStatus status,
		String message
	) throws IOException {
		ApiErrorResponse body = new ApiErrorResponse(
			Instant.now(),
			status.value(),
			status.getReasonPhrase(),
			message,
			request.getRequestURI()
		);
		response.setStatus(status.value());
		response.setContentType(MediaType.APPLICATION_JSON_VALUE);
		objectMapper.writeValue(response.getOutputStream(), body);
	}
}
