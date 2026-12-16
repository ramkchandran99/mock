package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Request payload for creating or updating a mock test question entry.
 */
@Schema(description = "Mock test questions save/update request payload")
public record MockTestQuestionsRequest(
	@Schema(description = "ID of the associated mock test log", example = "1")
	Long mockTestLogId,

	@Schema(description = "ID of the user taking the mock test", example = "1")
	Long userId,

	@Schema(description = "ID of the exam", example = "1")
	Long examId,

	@Schema(description = "ID of the question from question bank", example = "10")
	Long questionId,

	@Schema(description = "Exam section name", example = "Quant")
	String section,

	@Schema(description = "Display order of the question in the mock test", example = "1")
	Integer questionOrder,

	@Schema(description = "Answer selected by the user", example = "O(log n)")
	String selectedAnswer,

	@Schema(description = "Correct answer for the question", example = "O(log n)")
	String correctAnswer,

	@Schema(description = "Whether the selected answer is correct", example = "true")
	Boolean isCorrect,

	@Schema(description = "Question attempt status", example = "ANSWERED")
	String questionStatus,

	@Schema(description = "Marks awarded for this question", example = "2.0")
	Double marksAwarded,

	@Schema(description = "Negative marks deducted for this question", example = "0.0")
	Double minusMarks,

	@Schema(description = "Time spent on this question in seconds", example = "45")
	Integer timeSpentInSec
) {
}
