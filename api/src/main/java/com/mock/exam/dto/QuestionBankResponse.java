package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

/**
 * Response payload representing a persisted question bank entry.
 */
@Schema(description = "Question bank response payload")
public record QuestionBankResponse(
	@Schema(description = "Unique question ID", example = "1")
	Long id,

	@Schema(description = "Question prompt text")
	String question,

	@Schema(description = "JSON representation of answer choices")
	String choices,

	@Schema(description = "Correct answer")
	String answer,

	@Schema(description = "Detailed explanation for the correct answer")
	String explaination,

	@Schema(description = "Primary category")
	String category,

	@Schema(description = "Sub-category")
	String subCategory,

	@Schema(description = "Record creation timestamp")
	Instant createdAt,

	@Schema(description = "Record last update timestamp")
	Instant updatedAt,

	@Schema(description = "User who created the record")
	String createdBy,

	@Schema(description = "User who last updated the record")
	String updatedBy
) {
}
