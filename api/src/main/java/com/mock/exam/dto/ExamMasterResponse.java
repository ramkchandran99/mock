package com.mock.exam.dto;

import java.util.List;
import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Exam master response payload")
public record ExamMasterResponse(

		@Schema(description = "Unique exam ID") Long id,

		@Schema(description = "Name of the exam") String examName,

		@Schema(description = "Stage or tier of the exam") String examStage,

		@Schema(description = "Exam description") String description,

		@Schema(description = "JSON representation of exam sections") List<String> sections,

		@Schema(description = "JSON representation of section-wise marks") Map<String, Integer> marks,

		@Schema(description = "JSON representation of section-wise time allocation") Map<String, Integer> time,

		@Schema(description = "Total exam duration in minutes") int totalTime,

		@Schema(description = "Maximum total marks for the exam") int totalMarks) {
}
