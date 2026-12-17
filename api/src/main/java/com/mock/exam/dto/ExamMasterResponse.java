package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;


@Schema(description = "Exam master response payload")
public record ExamMasterResponse(

	@Schema(description = "Unique exam ID")
	Long id,

	@Schema(description = "Name of the exam")
	String examName,

	@Schema(description = "Stage or tier of the exam")
	String examStage,

	@Schema(description = "Exam description")
	String description,

	@Schema(description = "JSON representation of exam sections")
	String sections,

	@Schema(description = "JSON representation of section-wise marks")
	String marks,

	@Schema(description = "JSON representation of section-wise time allocation")
	String time,

	@Schema(description = "Total exam duration in minutes")
	int totalTime,

	@Schema(description = "Maximum total marks for the exam")
	int totalMarks
) {
}
