package com.mock.exam.service.impl;

import com.mock.exam.dto.MockTestQuestionsRequest;
import com.mock.exam.dto.MockTestQuestionsResponse;
import com.mock.exam.exception.ResourceNotFoundException;
import com.mock.exam.model.MockTestQuestions;
import com.mock.exam.repository.MockTestQuestionsRepository;
import com.mock.exam.service.MockTestQuestionsService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Default implementation of {@link MockTestQuestionsService} backed by JPA.
 */
@Service
@RequiredArgsConstructor
public class MockTestQuestionsServiceImpl implements MockTestQuestionsService {

	private final MockTestQuestionsRepository mockTestQuestionsRepository;

	@Override
	@Transactional
	public MockTestQuestionsResponse save(MockTestQuestionsRequest request) {
		MockTestQuestions entity = new MockTestQuestions();
		applyRequest(entity, request);
		return toResponse(mockTestQuestionsRepository.save(entity));
	}

	@Override
	@Transactional(readOnly = true)
	public MockTestQuestionsResponse getById(Long id) {
		return toResponse(findEntityById(id));
	}

	@Override
	@Transactional
	public MockTestQuestionsResponse update(Long id, MockTestQuestionsRequest request) {
		MockTestQuestions existing = findEntityById(id);
		applyRequest(existing, request);
		return toResponse(mockTestQuestionsRepository.save(existing));
	}

	@Override
	@Transactional(readOnly = true)
	public List<MockTestQuestionsResponse> getAll(Long mockTestLogId, Long examId, Long userId) {
		List<MockTestQuestions> entities;
		if (mockTestLogId != null) {
			long validLogId = ServiceValidationHelper.requirePositiveId(mockTestLogId, "mockTestLogId");
			entities = mockTestQuestionsRepository.findByMockTestLogId(validLogId);
		} else if (examId != null && userId != null) {
			long validExamId = ServiceValidationHelper.requirePositiveId(examId, "examId");
			long validUserId = ServiceValidationHelper.requirePositiveId(userId, "userId");
			entities = mockTestQuestionsRepository.findByExamIdAndUserId(validExamId, validUserId);
		} else if (examId != null) {
			long validExamId = ServiceValidationHelper.requirePositiveId(examId, "examId");
			entities = mockTestQuestionsRepository.findByExamId(validExamId);
		} else if (userId != null) {
			long validUserId = ServiceValidationHelper.requirePositiveId(userId, "userId");
			entities = mockTestQuestionsRepository.findByUserId(validUserId);
		} else {
			entities = mockTestQuestionsRepository.findAll();
		}

		return entities.stream().map(this::toResponse).toList();
	}

	private MockTestQuestions findEntityById(Long id) {
		long validId = ServiceValidationHelper.requirePositiveId(id, "MockTestQuestions ID");
		return mockTestQuestionsRepository.findById(validId)
			.orElseThrow(() -> new ResourceNotFoundException("MockTestQuestions not found with id: " + validId));
	}

	private void applyRequest(MockTestQuestions entity, MockTestQuestionsRequest request) {
		ServiceValidationHelper.requireNonNullRequest(request, "MockTestQuestions request");
		entity.setMockTestLogId(ServiceValidationHelper.nonNegativeOrZero(request.mockTestLogId(), "mockTestLogId"));
		entity.setUserId(ServiceValidationHelper.nonNegativeOrZero(request.userId(), "userId"));
		entity.setExamId(ServiceValidationHelper.nonNegativeOrZero(request.examId(), "examId"));
		entity.setQuestionId(ServiceValidationHelper.requirePositiveId(request.questionId(), "questionId"));
		entity.setSection(ServiceValidationHelper.trimToNull(request.section()));
		entity.setQuestionOrder(ServiceValidationHelper.nonNegativeOrZero(request.questionOrder(), "questionOrder"));
		entity.setSelectedAnswer(ServiceValidationHelper.trimToNull(request.selectedAnswer()));
		entity.setCorrectAnswer(ServiceValidationHelper.trimToNull(request.correctAnswer()));
		entity.setCorrect(Boolean.TRUE.equals(request.isCorrect()));
		entity.setQuestionStatus(ServiceValidationHelper.trimToNull(request.questionStatus()));
		entity.setMarksAwarded(ServiceValidationHelper.finiteOrZero(request.marksAwarded(), "marksAwarded"));
		entity.setMinusMarks(ServiceValidationHelper.nonNegativeOrZero(request.minusMarks(), "minusMarks"));
		entity.setTimeSpentInSec(
			ServiceValidationHelper.nonNegativeOrZero(request.timeSpentInSec(), "timeSpentInSec")
		);
	}

	private MockTestQuestionsResponse toResponse(MockTestQuestions entity) {
		return new MockTestQuestionsResponse(
			entity.getId(),
			entity.getMockTestLogId(),
			entity.getUserId(),
			entity.getExamId(),
			entity.getQuestionId(),
			entity.getSection(),
			entity.getQuestionOrder(),
			entity.getSelectedAnswer(),
			entity.getCorrectAnswer(),
			entity.isCorrect(),
			entity.getQuestionStatus(),
			entity.getMarksAwarded(),
			entity.getMinusMarks(),
			entity.getTimeSpentInSec(),
			entity.getCreatedAt(),
			entity.getUpdatedAt(),
			entity.getCreatedBy(),
			entity.getUpdatedBy()
		);
	}
}
