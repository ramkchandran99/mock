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
@Table(name = "question_bank")
@Entity
public class QuestionBank extends Auditable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "question", columnDefinition = "text")
	private String question;

	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "choices", columnDefinition = "JSONB")
	private String choices;

	@Column(name = "answer")
	private String answer;

	@Column(name = "explaination", columnDefinition = "text")
	private String explaination;

	@Column(name = "category")
	private String category;

	@Column(name = "sub_category")
	private String subCategory;

}