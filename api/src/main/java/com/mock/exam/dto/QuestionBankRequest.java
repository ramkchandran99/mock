package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Request payload for creating or updating a question bank entry.
 */
@Schema(description = "Question bank save/update request payload")
public record QuestionBankRequest(
	@Schema(description = "Question prompt text", example = "What is the time complexity of binary search?")
	String question,

	@Schema(description = "JSON array or object representing answer choices", example = "[\"O(1)\",\"O(log n)\",\"O(n)\",\"O(n log n)\"]")
	String choices,

	@Schema(description = "Correct answer", example = "O(log n)")
	String answer,

	@Schema(description = "Detailed explanation for the correct answer", example = "Binary search halves the search interval in each step.")
	String explaination,

	@Schema(description = "Primary category", example = "Algorithms")
	String category,

	@Schema(description = "Sub-category", example = "Searching")
	String subCategory
) {
}
