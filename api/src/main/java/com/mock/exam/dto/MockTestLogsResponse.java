package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

/**
 * Response payload representing a persisted mock test log entry.
 */
@Schema(description = "Mock test logs response payload")
public record MockTestLogsResponse(
	@Schema(description = "Unique log ID", example = "1")
	Long id,

	@Schema(description = "ID of the user taking the mock test")
	long userId,

	@Schema(description = "ID of the exam being attempted")
	long examId,

	@Schema(description = "Configured exam duration in seconds")
	int examTimeInSec,

	@Schema(description = "Time spent by the user in seconds")
	int timeUtilizedInSec,

	@Schema(description = "Remaining time in seconds")
	int pendingTimeInSec,

	@Schema(description = "Number of questions answered")
	int questionsAnswered,

	@Schema(description = "Number of correct answers")
	int correctAnswers,

	@Schema(description = "Number of wrong answers")
	int wrongAnswers,

	@Schema(description = "Number of skipped questions")
	int skippedQuestions,

	@Schema(description = "Total net marks scored")
	double totalMarks,

	@Schema(description = "Negative marks deducted")
	double minusMarks,

	@Schema(description = "JSON representation of section-wise marks")
	String sectionalMarks,

	@Schema(description = "JSON representation of section-wise negative marks")
	String sectionalMinusMarks,

	@Schema(description = "Current exam attempt status")
	String examStatus,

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
