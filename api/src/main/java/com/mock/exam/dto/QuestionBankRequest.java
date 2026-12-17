package com.mock.exam.dto;

import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Question bank save/update request payload")
public record QuestionBankRequest(

		@Schema(description = "Question id", example = "1") Long id,

		@Schema(description = "Question prompt text", example = "What is the time complexity of binary search?") String question,

		@Schema(description = "JSON array or object representing answer choices") Map<String, Object> choices,

		@Schema(description = "Correct answer", example = "O(log n)") String answer,

		@Schema(description = "Detailed explanation for the correct answer", example = "Binary search halves the search interval in each step.") String explaination,

		@Schema(description = "Primary category", example = "Algorithms") String category,

		@Schema(description = "Sub-category", example = "Searching") String subCategory) {
}
