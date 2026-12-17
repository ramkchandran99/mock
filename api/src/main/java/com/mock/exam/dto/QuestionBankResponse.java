package com.mock.exam.dto;

import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Question bank response payload")
public record QuestionBankResponse(@Schema(description = "Unique question ID", example = "1") Long id,

		@Schema(description = "Question prompt text") String question,

		@Schema(description = "JSON representation of answer choices") Map<String, Object> choices,

		@Schema(description = "Correct answer") String answer,

		@Schema(description = "Detailed explanation for the correct answer") String explaination,

		@Schema(description = "Primary category") String category,

		@Schema(description = "Sub-category") String subCategory) {
}
