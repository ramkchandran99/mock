package com.mock.exam.dto;

import java.util.List;
import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Exam master save/update request payload")
public record ExamMasterRequest(

		@Schema(description = "Unique exam ID", example = "1") long id,

		@Schema(description = "Name of the exam", example = "SSC CGL Mock Test 1") String examName,

		@Schema(description = "Stage or tier of the exam", example = "Tier 1") String examStage,

		@Schema(description = "Exam description", example = "Full-length mock exam covering 4 sections.") String description,

		@Schema(description = "JSON representation of exam sections", example = "[\"Quant\",\"Reasoning\",\"English\",\"GA\"]") List<String> sections,

		@Schema(description = "JSON representation of section-wise marks", example = "{\"Quant\":50,\"Reasoning\":50}") Map<String, Integer> marks,

		@Schema(description = "JSON representation of section-wise time allocation", example = "{\"Quant\":15,\"Reasoning\":15}") Map<String, Integer> time,

		@Schema(description = "Total exam duration in minutes", example = "60") Integer totalTime,

		@Schema(description = "Maximum total marks for the exam", example = "200") Integer totalMarks) {
}
