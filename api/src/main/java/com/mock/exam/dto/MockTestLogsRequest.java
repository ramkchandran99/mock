package com.mock.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Request payload for creating or updating a mock test log entry.
 */
@Schema(description = "Mock test logs save/update request payload")
public record MockTestLogsRequest(
	@Schema(description = "ID of the user taking the mock test", example = "1")
	Long userId,

	@Schema(description = "ID of the exam being attempted", example = "1")
	Long examId,

	@Schema(description = "Configured exam duration in seconds", example = "3600")
	Integer examTimeInSec,

	@Schema(description = "Time spent by the user in seconds", example = "2400")
	Integer timeUtilizedInSec,

	@Schema(description = "Remaining time in seconds", example = "1200")
	Integer pendingTimeInSec,

	@Schema(description = "Number of questions answered", example = "80")
	Integer questionsAnswered,

	@Schema(description = "Number of correct answers", example = "70")
	Integer correctAnswers,

	@Schema(description = "Number of wrong answers", example = "10")
	Integer wrongAnswers,

	@Schema(description = "Number of skipped questions", example = "20")
	Integer skippedQuestions,

	@Schema(description = "Total net marks scored", example = "135.0")
	Double totalMarks,

	@Schema(description = "Negative marks deducted", example = "5.0")
	Double minusMarks,

	@Schema(description = "JSON representation of section-wise marks", example = "{\"Quant\":45.0,\"Reasoning\":40.0}")
	String sectionalMarks,

	@Schema(description = "JSON representation of section-wise negative marks", example = "{\"Quant\":2.5,\"Reasoning\":2.5}")
	String sectionalMinusMarks,

	@Schema(description = "Current exam attempt status", example = "COMPLETED")
	String examStatus
) {
}
