package com.mock.exam.repository;

import com.mock.exam.model.MockTestQuestions;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link MockTestQuestions} persistence operations.
 */
public interface MockTestQuestionsRepository extends JpaRepository<MockTestQuestions, Long> {

	List<MockTestQuestions> findByMockTestLogId(long mockTestLogId);

	List<MockTestQuestions> findByExamId(long examId);

	List<MockTestQuestions> findByUserId(long userId);

	List<MockTestQuestions> findByQuestionId(long questionId);

	List<MockTestQuestions> findByExamIdAndUserId(long examId, long userId);
}
