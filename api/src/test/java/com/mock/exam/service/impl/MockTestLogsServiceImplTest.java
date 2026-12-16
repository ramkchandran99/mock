package com.mock.exam.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.mock.exam.dto.MockTestLogsRequest;
import com.mock.exam.dto.MockTestLogsResponse;
import com.mock.exam.exception.InvalidRequestException;
import com.mock.exam.exception.ResourceNotFoundException;
import com.mock.exam.model.MockTestLogs;
import com.mock.exam.repository.MockTestLogsRepository;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import tools.jackson.databind.ObjectMapper;

@ExtendWith(MockitoExtension.class)
class MockTestLogsServiceImplTest {

	@Mock
	private MockTestLogsRepository mockTestLogsRepository;

	@Spy
	private ObjectMapper objectMapper = new ObjectMapper();

	@InjectMocks
	private MockTestLogsServiceImpl mockTestLogsService;

	@Test
	void savePersistsValidMockTestLog() {
		MockTestLogsRequest request = new MockTestLogsRequest(
			1L,
			2L,
			3600,
			2400,
			1200,
			80,
			70,
			10,
			20,
			135.0,
			5.0,
			"{\"Quant\":45.0}",
			"{\"Quant\":2.5}",
			" COMPLETED "
		);

		MockTestLogs saved = buildEntity(10L, 1L, 2L, "COMPLETED", 135.0);
		when(mockTestLogsRepository.save(any(MockTestLogs.class))).thenReturn(saved);

		MockTestLogsResponse response = mockTestLogsService.save(request);

		assertThat(response.id()).isEqualTo(10L);
		assertThat(response.userId()).isEqualTo(1L);
		assertThat(response.examId()).isEqualTo(2L);
		assertThat(response.sectionalMinusMarks()).isEqualTo("{\"Quant\":2.5}");
		assertThat(response.examStatus()).isEqualTo("COMPLETED");
		verify(mockTestLogsRepository).save(any(MockTestLogs.class));
	}

	@Test
	void saveThrowsInvalidRequestWhenUserIdNotPositive() {
		MockTestLogsRequest request = new MockTestLogsRequest(
			0L,
			2L,
			3600,
			100,
			3500,
			10,
			8,
			2,
			0,
			15.0,
			1.0,
			null,
			null,
			"IN_PROGRESS"
		);

		assertThatThrownBy(() -> mockTestLogsService.save(request))
			.isInstanceOf(InvalidRequestException.class)
			.hasMessageContaining("userId");
	}

	@Test
	void getByIdThrowsResourceNotFoundWhenMissing() {
		when(mockTestLogsRepository.findById(77L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> mockTestLogsService.getById(77L))
			.isInstanceOf(ResourceNotFoundException.class);
	}

	@Test
	void updateModifiesExistingMockTestLog() {
		MockTestLogs existing = buildEntity(3L, 1L, 2L, "IN_PROGRESS", 50.0);
		when(mockTestLogsRepository.findById(3L)).thenReturn(Optional.of(existing));
		when(mockTestLogsRepository.save(any(MockTestLogs.class))).thenAnswer(inv -> inv.getArgument(0));

		MockTestLogsRequest request = new MockTestLogsRequest(
			1L,
			2L,
			3600,
			3000,
			600,
			90,
			75,
			15,
			10,
			142.5,
			7.5,
			"{\"Quant\":50.0}",
			"{\"Quant\":5.0}",
			"COMPLETED"
		);

		MockTestLogsResponse response = mockTestLogsService.update(3L, request);

		assertThat(response.id()).isEqualTo(3L);
		assertThat(response.sectionalMinusMarks()).isEqualTo("{\"Quant\":5.0}");
		assertThat(response.examStatus()).isEqualTo("COMPLETED");
		assertThat(response.totalMarks()).isEqualTo(142.5);
	}

	@Test
	void getAllFiltersByUserIdAndExamId() {
		MockTestLogs log = buildEntity(1L, 5L, 9L, "COMPLETED", 120.0);
		when(mockTestLogsRepository.findByUserIdAndExamId(5L, 9L)).thenReturn(List.of(log));

		List<MockTestLogsResponse> results = mockTestLogsService.getAll(5L, 9L);

		assertThat(results).hasSize(1);
		assertThat(results.get(0).userId()).isEqualTo(5L);
		assertThat(results.get(0).examId()).isEqualTo(9L);
	}

	private MockTestLogs buildEntity(long id, long userId, long examId, String examStatus, double totalMarks) {
		Instant now = Instant.now();
		MockTestLogs entity = new MockTestLogs();
		entity.setId(id);
		entity.setUserId(userId);
		entity.setExamId(examId);
		entity.setExamTimeInSec(3600);
		entity.setTimeUtilizedInSec(2400);
		entity.setPendingTimeInSec(1200);
		entity.setQuestionsAnswered(80);
		entity.setCorrectAnswers(70);
		entity.setWrongAnswers(10);
		entity.setSkippedQuestions(20);
		entity.setTotalMarks(totalMarks);
		entity.setMinusMarks(5.0);
		entity.setSectionalMarks("{\"Quant\":45.0}");
		entity.setSectionalMinusMarks("{\"Quant\":2.5}");
		entity.setExamStatus(examStatus);
		entity.setCreatedAt(now);
		entity.setUpdatedAt(now);
		entity.setCreatedBy("alice");
		entity.setUpdatedBy("alice");
		return entity;
	}
}
