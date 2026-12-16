package com.mock.exam.service;

import com.mock.exam.dto.MockTestQuestionsRequest;
import com.mock.exam.dto.MockTestQuestionsResponse;
import java.util.List;

/**
 * Service contract for managing {@link com.mock.exam.model.MockTestQuestions} records.
 */
public interface MockTestQuestionsService {

	MockTestQuestionsResponse save(MockTestQuestionsRequest request);

	MockTestQuestionsResponse getById(Long id);

	MockTestQuestionsResponse update(Long id, MockTestQuestionsRequest request);

	List<MockTestQuestionsResponse> getAll(Long mockTestLogId, Long examId, Long userId);
}
