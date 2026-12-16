package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Request payload for creating or updating an exam master definition.
 */
@Schema(description = "Exam master save/update request payload")
public record ExamMasterRequest(
	@Schema(description = "Name of the exam", example = "SSC CGL Mock Test 1")
	String examName,

	@Schema(description = "Stage or tier of the exam", example = "Tier 1")
	String examStage,

	@Schema(description = "Exam overview and instructions", example = "Full-length mock exam covering 4 sections.")
	String description,

	@Schema(description = "JSON representation of exam sections", example = "[\"Quant\",\"Reasoning\",\"English\",\"GA\"]")
	String sections,

	@Schema(description = "JSON representation of section-wise marks", example = "{\"Quant\":50,\"Reasoning\":50}")
	String marks,

	@Schema(description = "JSON representation of section-wise time allocation", example = "{\"Quant\":15,\"Reasoning\":15}")
	String time,

	@Schema(description = "Total exam duration in minutes", example = "60")
	Integer totalTime,

	@Schema(description = "Maximum total marks for the exam", example = "200")
	Integer totalMarks
) {
}
