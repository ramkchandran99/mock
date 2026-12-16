package com.mock.exam.controller;

import com.mock.exam.dto.ApiErrorResponse;
import com.mock.exam.dto.ExamMasterRequest;
import com.mock.exam.dto.ExamMasterResponse;
import com.mock.exam.service.ExamMasterService;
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
 * REST controller exposing CRUD endpoints for {@link com.mock.exam.model.ExamMaster}.
 */
@RestController
@RequestMapping("/api/exam-master")
@RequiredArgsConstructor
@Tag(name = "Exam Master", description = "Save, get, update, and list exam master definitions")
public class ExamMasterController {

	private final ExamMasterService examMasterService;

	@Operation(summary = "Save a new exam", description = "Creates a new exam master definition")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "Exam created successfully"),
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
	public ResponseEntity<ExamMasterResponse> save(@RequestBody ExamMasterRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(examMasterService.save(request));
	}

	@Operation(summary = "Get an exam by ID", description = "Retrieves a single exam master definition by its ID")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Exam retrieved successfully"),
		@ApiResponse(
			responseCode = "400",
			description = "Invalid exam ID",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		),
		@ApiResponse(
			responseCode = "404",
			description = "Exam not found",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@GetMapping("/{id}")
	public ResponseEntity<ExamMasterResponse> getById(@PathVariable Long id) {
		return ResponseEntity.ok(examMasterService.getById(id));
	}

	@Operation(summary = "Update an exam", description = "Updates an existing exam master definition by its ID")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Exam updated successfully"),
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
			description = "Exam not found",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@PutMapping("/{id}")
	public ResponseEntity<ExamMasterResponse> update(
		@PathVariable Long id,
		@RequestBody ExamMasterRequest request
	) {
		return ResponseEntity.ok(examMasterService.update(id, request));
	}

	@Operation(summary = "Get all exams", description = "Retrieves all exam master definitions, optionally filtered by examStage")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Exams retrieved successfully"),
		@ApiResponse(
			responseCode = "401",
			description = "Authentication required",
			content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
		)
	})
	@GetMapping
	public ResponseEntity<List<ExamMasterResponse>> getAll(
		@Parameter(description = "Optional exam stage filter") @RequestParam(required = false) String examStage
	) {
		return ResponseEntity.ok(examMasterService.getAll(examStage));
	}
}
