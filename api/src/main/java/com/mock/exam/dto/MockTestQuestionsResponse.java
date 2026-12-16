package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

/**
 * Response payload representing a persisted mock test question entry.
 */
@Schema(description = "Mock test questions response payload")
public record MockTestQuestionsResponse(
	@Schema(description = "Unique mock test question ID", example = "1")
	Long id,

	@Schema(description = "ID of the associated mock test log")
	long mockTestLogId,

	@Schema(description = "ID of the user taking the mock test")
	long userId,

	@Schema(description = "ID of the exam")
	long examId,

	@Schema(description = "ID of the question from question bank")
	long questionId,

	@Schema(description = "Exam section name")
	String section,

	@Schema(description = "Display order of the question in the mock test")
	int questionOrder,

	@Schema(description = "Answer selected by the user")
	String selectedAnswer,

	@Schema(description = "Correct answer for the question")
	String correctAnswer,

	@Schema(description = "Whether the selected answer is correct")
	boolean isCorrect,

	@Schema(description = "Question attempt status")
	String questionStatus,

	@Schema(description = "Marks awarded for this question")
	double marksAwarded,

	@Schema(description = "Negative marks deducted for this question")
	double minusMarks,

	@Schema(description = "Time spent on this question in seconds")
	int timeSpentInSec,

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
