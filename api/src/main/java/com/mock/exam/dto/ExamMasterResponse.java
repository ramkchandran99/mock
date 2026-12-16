package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

/**
 * Response payload representing a persisted exam master definition.
 */
@Schema(description = "Exam master response payload")
public record ExamMasterResponse(
	@Schema(description = "Unique exam ID", example = "1")
	Long id,

	@Schema(description = "Name of the exam")
	String examName,

	@Schema(description = "Stage or tier of the exam")
	String examStage,

	@Schema(description = "Exam overview and instructions")
	String description,

	@Schema(description = "JSON representation of exam sections")
	String sections,

	@Schema(description = "JSON representation of section-wise marks")
	String marks,

	@Schema(description = "JSON representation of section-wise time allocation")
	String time,

	@Schema(description = "Total exam duration")
	int totalTime,

	@Schema(description = "Maximum total marks for the exam")
	int totalMarks,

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
