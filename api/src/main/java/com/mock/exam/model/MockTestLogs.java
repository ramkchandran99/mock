package com.mock.exam.model;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Table(name = "mock_test_logs")
@Entity
public class MockTestLogs extends Auditable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "user_id")
	private long userId;

	@Column(name = "exam_id")
	private long examId;

	@Column(name = "exam_time_sec")
	private int examTimeInSec;

	@Column(name = "time_utilized_sec")
	private int timeUtilizedInSec;

	@Column(name = "pending_time_sec")
	private int pendingTimeInSec;

	@Column(name = "total_questions")
	private int totalQuestions;

	@Column(name = "questions_answered")
	private int questionsAnswered;

	@Column(name = "correct_answers")
	private int correctAnswers;

	@Column(name = "wrong_answers")
	private int wrongAnswers;

	@Column(name = "skipped_questions")
	private int skippedQuestions;

	@Column(name = "total_marks")
	private double totalMarks;

	@Column(name = "minus_marks")
	private double minusMarks;

	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "sec_marks", columnDefinition = "JSONB")
	private String sectionalMarks;

	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "sec_minus_marks", columnDefinition = "JSONB")
	private String sectionalMinusMarks;

	@Column(name = "exam_status")
	private String examStatus;

}