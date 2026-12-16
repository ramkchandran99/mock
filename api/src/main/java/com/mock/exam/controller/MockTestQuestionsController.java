package com.mock.exam.controller;

import com.mock.exam.dto.ApiErrorResponse;
import com.mock.exam.dto.MockTestQuestionsRequest;
import com.mock.exam.dto.MockTestQuestionsResponse;
import com.mock.exam.service.MockTestQuestionsService;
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
 * REST controller exposing CRUD endpoints for {@link com.mock.exam.model.MockTestQuestions}.
 */
@RestController
@RequestMapping("/api/mock-test-questions")
@RequiredArgsConstructor
@Tag(name = "Mock Test Questions", description = "Save, get, update, and list mock test questions")
public class MockTestQuestionsController {

	private final MockTestQuestionsService mockTestQuestionsService;

	@Operation(summary = "Save a new mock test question", description = "Creates a new mock test question entry")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "Mock test question created successfully"),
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
	public ResponseEntity<MockTestQuestionsResponse> save(@RequestBody MockTestQuestionsRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(mockTestQuestionsService.save(request));
	}

	@Operation(summary = "Get a mock test question by ID", description = "Retrieves a single mock test question entry by its ID")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Mock test question retrieved successfully"),
		@ApiResponse(
			responseCode = "400",
			description = "Invalid mock test question ID",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "404",
			description = "Mock test question not found",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@GetMapping("/{id}")
	public ResponseEntity<MockTestQuestionsResponse> getById(@PathVariable Long id) {
		return ResponseEntity.ok(mockTestQuestionsService.getById(id));
	}

	@Operation(summary = "Update a mock test question", description = "Updates an existing mock test question entry by its ID")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Mock test question updated successfully"),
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
			description = "Mock test question not found",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@PutMapping("/{id}")
	public ResponseEntity<MockTestQuestionsResponse> update(
		@PathVariable Long id,
		@RequestBody MockTestQuestionsRequest request
	) {
		return ResponseEntity.ok(mockTestQuestionsService.update(id, request));
	}

	@Operation(
		summary = "Get all mock test questions",
		description = "Retrieves all mock test question entries, optionally filtered by mockTestLogId, examId, and/or userId"
	)
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Mock test questions retrieved successfully"),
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
	public ResponseEntity<List<MockTestQuestionsResponse>> getAll(
		@Parameter(description = "Optional mock test log ID filter") @RequestParam(required = false) Long mockTestLogId,
		@Parameter(description = "Optional exam ID filter") @RequestParam(required = false) Long examId,
		@Parameter(description = "Optional user ID filter") @RequestParam(required = false) Long userId
	) {
		return ResponseEntity.ok(mockTestQuestionsService.getAll(mockTestLogId, examId, userId));
	}
}
