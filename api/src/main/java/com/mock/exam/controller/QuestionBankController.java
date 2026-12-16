package com.mock.exam.controller;

import com.mock.exam.dto.ApiErrorResponse;
import com.mock.exam.dto.QuestionBankRequest;
import com.mock.exam.dto.QuestionBankResponse;
import com.mock.exam.service.QuestionBankService;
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
 * REST controller exposing CRUD endpoints for {@link com.mock.exam.model.QuestionBank}.
 */
@RestController
@RequestMapping("/api/question-bank")
@RequiredArgsConstructor
@Tag(name = "Question Bank", description = "Save, get, update, and list question bank entries")
public class QuestionBankController {

	private final QuestionBankService questionBankService;

	@Operation(summary = "Save a new question", description = "Creates a new question bank entry")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "Question created successfully"),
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
	public ResponseEntity<QuestionBankResponse> save(@RequestBody QuestionBankRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(questionBankService.save(request));
	}

	@Operation(summary = "Get a question by ID", description = "Retrieves a single question bank entry by its ID")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Question retrieved successfully"),
		@ApiResponse(
			responseCode = "400",
			description = "Invalid question ID",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "404",
			description = "Question not found",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@GetMapping("/{id}")
	public ResponseEntity<QuestionBankResponse> getById(@PathVariable Long id) {
		return ResponseEntity.ok(questionBankService.getById(id));
	}

	@Operation(summary = "Update a question", description = "Updates an existing question bank entry by its ID")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Question updated successfully"),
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
			description = "Question not found",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@PutMapping("/{id}")
	public ResponseEntity<QuestionBankResponse> update(
		@PathVariable Long id,
		@RequestBody QuestionBankRequest request
	) {
		return ResponseEntity.ok(questionBankService.update(id, request));
	}

	@Operation(summary = "Get all questions", description = "Retrieves all question bank entries, optionally filtered by category and/or subCategory")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Questions retrieved successfully"),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@GetMapping
	public ResponseEntity<List<QuestionBankResponse>> getAll(
		@Parameter(description = "Optional category filter") @RequestParam(required = false) String category,
		@Parameter(description = "Optional sub-category filter") @RequestParam(required = false) String subCategory
	) {
		return ResponseEntity.ok(questionBankService.getAll(category, subCategory));
	}
}
