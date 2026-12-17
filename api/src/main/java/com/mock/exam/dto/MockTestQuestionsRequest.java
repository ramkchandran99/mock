package com.mock.exam.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MockTestQuestionsRequest {
	
	private long id;

	@Column(name = "mock_test_log_id")
	private long mockTestLogId;

	@Column(name = "user_id")
	private long userId;

	@Column(name = "exam_id")
	private long examId;

	@Column(name = "question_id")
	private long questionId;

	@Column(name = "section")
	private String section;

	@Column(name = "question_order")
	private int questionOrder;

	@Column(name = "selected_answer")
	private String selectedAnswer;

	@Column(name = "correct_answer")
	private String correctAnswer;

	@Column(name = "is_correct")
	private boolean isCorrect;

	@Column(name = "question_status")
	private String questionStatus;

	@Column(name = "marks_awarded")
	private double marksAwarded;

	@Column(name = "minus_marks")
	private double minusMarks;

	@Column(name = "time_spent_sec")
	private int timeSpentInSec;

}