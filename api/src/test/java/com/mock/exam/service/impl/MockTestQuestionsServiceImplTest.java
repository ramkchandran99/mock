package com.mock.exam.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.mock.exam.dto.MockTestQuestionsRequest;
import com.mock.exam.dto.MockTestQuestionsResponse;
import com.mock.exam.exception.InvalidRequestException;
import com.mock.exam.exception.ResourceNotFoundException;
import com.mock.exam.model.MockTestQuestions;
import com.mock.exam.repository.MockTestQuestionsRepository;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MockTestQuestionsServiceImplTest {

	@Mock
	private MockTestQuestionsRepository mockTestQuestionsRepository;

	@InjectMocks
	private MockTestQuestionsServiceImpl mockTestQuestionsService;

	@Test
	void savePersistsValidMockTestQuestion() {
		MockTestQuestionsRequest request = new MockTestQuestionsRequest(
			1L,
			2L,
			3L,
			10L,
			" Quant ",
			1,
			" 4 ",
			" 4 ",
			true,
			" ANSWERED ",
			2.0,
			0.0,
			45
		);

		MockTestQuestions saved = buildEntity(100L, 1L, 2L, 3L, 10L, "Quant", true);
		when(mockTestQuestionsRepository.save(any(MockTestQuestions.class))).thenReturn(saved);

		MockTestQuestionsResponse response = mockTestQuestionsService.save(request);

		assertThat(response.id()).isEqualTo(100L);
		assertThat(response.questionId()).isEqualTo(10L);
		assertThat(response.section()).isEqualTo("Quant");
		assertThat(response.isCorrect()).isTrue();
		verify(mockTestQuestionsRepository).save(any(MockTestQuestions.class));
	}

	@Test
	void saveThrowsInvalidRequestWhenQuestionIdNotPositive() {
		MockTestQuestionsRequest request = new MockTestQuestionsRequest(
			1L,
			2L,
			3L,
			0L,
			"Quant",
			1,
			"4",
			"4",
			true,
			"ANSWERED",
			2.0,
			0.0,
			45
		);

		assertThatThrownBy(() -> mockTestQuestionsService.save(request))
			.isInstanceOf(InvalidRequestException.class)
			.hasMessageContaining("questionId");
	}

	@Test
	void getByIdThrowsResourceNotFoundWhenMissing() {
		when(mockTestQuestionsRepository.findById(55L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> mockTestQuestionsService.getById(55L))
			.isInstanceOf(ResourceNotFoundException.class);
	}

	@Test
	void updateModifiesExistingMockTestQuestion() {
		MockTestQuestions existing = buildEntity(5L, 1L, 2L, 3L, 10L, "Quant", false);
		when(mockTestQuestionsRepository.findById(5L)).thenReturn(Optional.of(existing));
		when(mockTestQuestionsRepository.save(any(MockTestQuestions.class))).thenAnswer(inv -> inv.getArgument(0));

		MockTestQuestionsRequest request = new MockTestQuestionsRequest(
			1L,
			2L,
			3L,
			10L,
			"Reasoning",
			2,
			"B",
			"B",
			true,
			"ANSWERED",
			2.0,
			0.0,
			30
		);

		MockTestQuestionsResponse response = mockTestQuestionsService.update(5L, request);

		assertThat(response.id()).isEqualTo(5L);
		assertThat(response.section()).isEqualTo("Reasoning");
		assertThat(response.isCorrect()).isTrue();
		assertThat(response.marksAwarded()).isEqualTo(2.0);
	}

	@Test
	void getAllFiltersByMockTestLogId() {
		MockTestQuestions item = buildEntity(1L, 7L, 2L, 3L, 10L, "Quant", true);
		when(mockTestQuestionsRepository.findByMockTestLogId(7L)).thenReturn(List.of(item));

		List<MockTestQuestionsResponse> results = mockTestQuestionsService.getAll(7L, null, null);

		assertThat(results).hasSize(1);
		assertThat(results.get(0).mockTestLogId()).isEqualTo(7L);
	}

	private MockTestQuestions buildEntity(
		long id,
		long mockTestLogId,
		long userId,
		long examId,
		long questionId,
		String section,
		boolean isCorrect
	) {
		Instant now = Instant.now();
		MockTestQuestions entity = new MockTestQuestions();
		entity.setId(id);
		entity.setMockTestLogId(mockTestLogId);
		entity.setUserId(userId);
		entity.setExamId(examId);
		entity.setQuestionId(questionId);
		entity.setSection(section);
		entity.setQuestionOrder(1);
		entity.setSelectedAnswer("4");
		entity.setCorrectAnswer("4");
		entity.setCorrect(isCorrect);
		entity.setQuestionStatus("ANSWERED");
		entity.setMarksAwarded(2.0);
		entity.setMinusMarks(0.0);
		entity.setTimeSpentInSec(45);
		entity.setCreatedAt(now);
		entity.setUpdatedAt(now);
		entity.setCreatedBy("alice");
		entity.setUpdatedBy("alice");
		return entity;
	}
}
