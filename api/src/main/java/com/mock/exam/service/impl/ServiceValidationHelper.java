package com.mock.exam.service.impl;

import com.mock.exam.exception.InvalidRequestException;
import org.springframework.util.StringUtils;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

/**
 * Shared validation and normalization helpers used by CRUD service implementations.
 */
final class ServiceValidationHelper {

	private ServiceValidationHelper() {
	}

	static void requireNonNullRequest(Object request, String label) {
		if (request == null) {
			throw new InvalidRequestException(label + " must not be null");
		}
	}

	static long requirePositiveId(Long id, String fieldName) {
		if (id == null || id <= 0) {
			throw new InvalidRequestException(fieldName + " must be a positive number");
		}
		return id;
	}

	static String requireNonBlank(String value, String fieldName) {
		if (!StringUtils.hasText(value)) {
			throw new InvalidRequestException(fieldName + " must not be blank");
		}
		return value.trim();
	}

	static String trimToNull(String value) {
		if (!StringUtils.hasText(value)) {
			return null;
		}
		return value.trim();
	}

	static String validateOptionalJson(String json, String fieldName, ObjectMapper objectMapper) {
		if (json == null) {
			return null;
		}
		if (!StringUtils.hasText(json)) {
			throw new InvalidRequestException(fieldName + " must be valid JSON");
		}
		String trimmed = json.trim();
		try {
			objectMapper.readTree(trimmed);
		} catch (JacksonException ex) {
			throw new InvalidRequestException(fieldName + " must be valid JSON");
		}
		return trimmed;
	}

	static long nonNegativeOrZero(Long value, String fieldName) {
		if (value == null) {
			return 0L;
		}
		if (value < 0L) {
			throw new InvalidRequestException(fieldName + " must be non-negative");
		}
		return value;
	}

	static int nonNegativeOrZero(Integer value, String fieldName) {
		if (value == null) {
			return 0;
		}
		if (value < 0) {
			throw new InvalidRequestException(fieldName + " must be non-negative");
		}
		return value;
	}

	static double nonNegativeOrZero(Double value, String fieldName) {
		if (value == null) {
			return 0.0;
		}
		if (!Double.isFinite(value) || value < 0.0) {
			throw new InvalidRequestException(fieldName + " must be a non-negative finite number");
		}
		return value;
	}

	static double finiteOrZero(Double value, String fieldName) {
		if (value == null) {
			return 0.0;
		}
		if (!Double.isFinite(value)) {
			throw new InvalidRequestException(fieldName + " must be a finite number");
		}
		return value;
	}
}
