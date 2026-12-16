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
@Table(name = "exam_master")
@Entity
public class ExamMaster extends Auditable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "exam_name")
	private String examName;

	@Column(name = "exam_stage")
	private String examStage;

	@Column(name = "description", columnDefinition = "text")
	private String description;

	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "sections", columnDefinition = "JSONB")
	private String sections;

	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "marks", columnDefinition = "JSONB")
	private String marks;

	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "time", columnDefinition = "JSONB")
	private String time;

	@Column(name = "total_time")
	private int totalTime;

	@Column(name = "total_marks")
	private int totalMarks;

}