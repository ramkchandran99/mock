package com.mock.exam.controller;

import com.mock.exam.dto.ApiErrorResponse;
import com.mock.exam.dto.MockTestLogsRequest;
import com.mock.exam.dto.MockTestLogsResponse;
import com.mock.exam.service.MockTestLogsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing CRUD endpoints for {@link com.mock.exam.model.MockTestLogs}.
 */
@RestController
@RequestMapping("/api/mock-test-logs")
@RequiredArgsConstructor
@Tag(name = "Mock Test Logs", description = "Save, get, update, and list mock test logs")
public class MockTestLogsController {

	private final MockTestLogsService mockTestLogsService;

	@Operation(summary = "Save a new mock test log", description = "Creates a new mock test log entry")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "Mock test log created successfully"),
		@ApiResponse(
			responseCode = "400",
			description = "Invalid request payload",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@PostMapping
	public ResponseEntity<MockTestLogsResponse> save(@RequestBody MockTestLogsRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(mockTestLogsService.save(request));
	}

	@Operation(summary = "Get a mock test log by ID", description = "Retrieves a single mock test log entry by its ID")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Mock test log retrieved successfully"),
		@ApiResponse(
			responseCode = "400",
			description = "Invalid mock test log ID",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "404",
			description = "Mock test log not found",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@GetMapping("/{id}")
	public ResponseEntity<MockTestLogsResponse> getById(@PathVariable Long id) {
		return ResponseEntity.ok(mockTestLogsService.getById(id));
	}

	@Operation(summary = "Update a mock test log", description = "Updates an existing mock test log entry by its ID")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Mock test log updated successfully"),
		@ApiResponse(
			responseCode = "400",
			description = "Invalid request payload or ID",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "404",
			description = "Mock test log not found",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@PutMapping("/{id}")
	public ResponseEntity<MockTestLogsResponse> update(
		@PathVariable Long id,
		@RequestBody MockTestLogsRequest request
	) {
		return ResponseEntity.ok(mockTestLogsService.update(id, request));
	}

	@Operation(summary = "Get all mock test logs", description = "Retrieves all mock test log entries, optionally filtered by userId and/or examId")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Mock test logs retrieved successfully"),
		@ApiResponse(
			responseCode = "400",
			description = "Invalid filter parameter",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@GetMapping
	public ResponseEntity<List<MockTestLogsResponse>> getAll(
		@Parameter(description = "Optional user ID filter") @RequestParam(required = false) Long userId,
		@Parameter(description = "Optional exam ID filter") @RequestParam(required = false) Long examId
	) {
		return ResponseEntity.ok(mockTestLogsService.getAll(userId, examId));
	}
}
