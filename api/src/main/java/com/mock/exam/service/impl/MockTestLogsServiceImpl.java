package com.mock.exam.service.impl;

import com.mock.exam.dto.MockTestLogsRequest;
import com.mock.exam.dto.MockTestLogsResponse;
import com.mock.exam.exception.ResourceNotFoundException;
import com.mock.exam.model.MockTestLogs;
import com.mock.exam.repository.MockTestLogsRepository;
import com.mock.exam.service.MockTestLogsService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Default implementation of {@link MockTestLogsService} backed by JPA.
 */
@Service
@RequiredArgsConstructor
public class MockTestLogsServiceImpl implements MockTestLogsService {

	private final MockTestLogsRepository mockTestLogsRepository;
	private final ObjectMapper objectMapper;

	@Override
	@Transactional
	public MockTestLogsResponse save(MockTestLogsRequest request) {
		MockTestLogs entity = new MockTestLogs();
		applyRequest(entity, request);
		return toResponse(mockTestLogsRepository.save(entity));
	}

	@Override
	@Transactional(readOnly = true)
	public MockTestLogsResponse getById(Long id) {
		return toResponse(findEntityById(id));
	}

	@Override
	@Transactional
	public MockTestLogsResponse update(Long id, MockTestLogsRequest request) {
		MockTestLogs existing = findEntityById(id);
		applyRequest(existing, request);
		return toResponse(mockTestLogsRepository.save(existing));
	}

	@Override
	@Transactional(readOnly = true)
	public List<MockTestLogsResponse> getAll(Long userId, Long examId) {
		List<MockTestLogs> entities;
		if (userId != null && examId != null) {
			long validUserId = ServiceValidationHelper.requirePositiveId(userId, "userId");
			long validExamId = ServiceValidationHelper.requirePositiveId(examId, "examId");
			entities = mockTestLogsRepository.findByUserIdAndExamId(validUserId, validExamId);
		} else if (userId != null) {
			long validUserId = ServiceValidationHelper.requirePositiveId(userId, "userId");
			entities = mockTestLogsRepository.findByUserId(validUserId);
		} else if (examId != null) {
			long validExamId = ServiceValidationHelper.requirePositiveId(examId, "examId");
			entities = mockTestLogsRepository.findByExamId(validExamId);
		} else {
			entities = mockTestLogsRepository.findAll();
		}

		return entities.stream().map(this::toResponse).toList();
	}

	private MockTestLogs findEntityById(Long id) {
		long validId = ServiceValidationHelper.requirePositiveId(id, "MockTestLogs ID");
		return mockTestLogsRepository.findById(validId)
			.orElseThrow(() -> new ResourceNotFoundException("MockTestLogs not found with id: " + validId));
	}

	private void applyRequest(MockTestLogs entity, MockTestLogsRequest request) {
		ServiceValidationHelper.requireNonNullRequest(request, "MockTestLogs request");
		entity.setUserId(ServiceValidationHelper.requirePositiveId(request.userId(), "userId"));
		entity.setExamId(ServiceValidationHelper.requirePositiveId(request.examId(), "examId"));
		entity.setExamTimeInSec(ServiceValidationHelper.nonNegativeOrZero(request.examTimeInSec(), "examTimeInSec"));
		entity.setTimeUtilizedInSec(
			ServiceValidationHelper.nonNegativeOrZero(request.timeUtilizedInSec(), "timeUtilizedInSec")
		);
		entity.setPendingTimeInSec(
			ServiceValidationHelper.nonNegativeOrZero(request.pendingTimeInSec(), "pendingTimeInSec")
		);
		entity.setQuestionsAnswered(
			ServiceValidationHelper.nonNegativeOrZero(request.questionsAnswered(), "questionsAnswered")
		);
		entity.setCorrectAnswers(ServiceValidationHelper.nonNegativeOrZero(request.correctAnswers(), "correctAnswers"));
		entity.setWrongAnswers(ServiceValidationHelper.nonNegativeOrZero(request.wrongAnswers(), "wrongAnswers"));
		entity.setSkippedQuestions(
			ServiceValidationHelper.nonNegativeOrZero(request.skippedQuestions(), "skippedQuestions")
		);
		entity.setTotalMarks(ServiceValidationHelper.finiteOrZero(request.totalMarks(), "totalMarks"));
		entity.setMinusMarks(ServiceValidationHelper.nonNegativeOrZero(request.minusMarks(), "minusMarks"));
		entity.setSectionalMarks(
			ServiceValidationHelper.validateOptionalJson(request.sectionalMarks(), "sectionalMarks", objectMapper)
		);
		entity.setSectionalMinusMarks(
			ServiceValidationHelper.validateOptionalJson(
				request.sectionalMinusMarks(),
				"sectionalMinusMarks",
				objectMapper
			)
		);
		entity.setExamStatus(ServiceValidationHelper.requireNonBlank(request.examStatus(), "examStatus"));
	}

	private MockTestLogsResponse toResponse(MockTestLogs entity) {
		return new MockTestLogsResponse(
			entity.getId(),
			entity.getUserId(),
			entity.getExamId(),
			entity.getExamTimeInSec(),
			entity.getTimeUtilizedInSec(),
			entity.getPendingTimeInSec(),
			entity.getQuestionsAnswered(),
			entity.getCorrectAnswers(),
			entity.getWrongAnswers(),
			entity.getSkippedQuestions(),
			entity.getTotalMarks(),
			entity.getMinusMarks(),
			entity.getSectionalMarks(),
			entity.getSectionalMinusMarks(),
			entity.getExamStatus(),
			entity.getCreatedAt(),
			entity.getUpdatedAt(),
			entity.getCreatedBy(),
			entity.getUpdatedBy()
		);
	}
}
