package com.mock.exam.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.mock.exam.dto.ExamMasterRequest;
import com.mock.exam.dto.ExamMasterResponse;
import com.mock.exam.exception.InvalidRequestException;
import com.mock.exam.exception.ResourceNotFoundException;
import com.mock.exam.model.ExamMaster;
import com.mock.exam.repository.ExamMasterRepository;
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
class ExamMasterServiceImplTest {

	@Mock
	private ExamMasterRepository examMasterRepository;

	@Spy
	private ObjectMapper objectMapper = new ObjectMapper();

	@InjectMocks
	private ExamMasterServiceImpl examMasterService;

	@Test
	void savePersistsValidExamMaster() {
		ExamMasterRequest request = new ExamMasterRequest(
			" SSC CGL ",
			" Tier 1 ",
			" Full mock ",
			"[\"Quant\",\"English\"]",
			"{\"Quant\":50,\"English\":50}",
			"{\"Quant\":30,\"English\":30}",
			60,
			100
		);

		ExamMaster saved = buildEntity(1L, "SSC CGL", "Tier 1", 60, 100);
		when(examMasterRepository.save(any(ExamMaster.class))).thenReturn(saved);

		ExamMasterResponse response = examMasterService.save(request);

		assertThat(response.id()).isEqualTo(1L);
		assertThat(response.examName()).isEqualTo("SSC CGL");
		assertThat(response.totalTime()).isEqualTo(60);
		assertThat(response.totalMarks()).isEqualTo(100);
		verify(examMasterRepository).save(any(ExamMaster.class));
	}

	@Test
	void saveThrowsInvalidRequestWhenTotalMarksNegative() {
		ExamMasterRequest request = new ExamMasterRequest(
			"SSC CGL",
			"Tier 1",
			null,
			null,
			null,
			null,
			60,
			-10
		);

		assertThatThrownBy(() -> examMasterService.save(request))
			.isInstanceOf(InvalidRequestException.class)
			.hasMessageContaining("totalMarks");
	}

	@Test
	void getByIdThrowsResourceNotFoundWhenMissing() {
		when(examMasterRepository.findById(42L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> examMasterService.getById(42L))
			.isInstanceOf(ResourceNotFoundException.class);
	}

	@Test
	void updateModifiesExistingExamMaster() {
		ExamMaster existing = buildEntity(2L, "Old Exam", "Prelims", 45, 100);
		when(examMasterRepository.findById(2L)).thenReturn(Optional.of(existing));
		when(examMasterRepository.save(any(ExamMaster.class))).thenAnswer(inv -> inv.getArgument(0));

		ExamMasterRequest request = new ExamMasterRequest(
			"Updated Exam",
			"Mains",
			"Updated desc",
			"[\"GA\"]",
			"{\"GA\":100}",
			"{\"GA\":90}",
			90,
			100
		);

		ExamMasterResponse response = examMasterService.update(2L, request);

		assertThat(response.id()).isEqualTo(2L);
		assertThat(response.examName()).isEqualTo("Updated Exam");
		assertThat(response.examStage()).isEqualTo("Mains");
		assertThat(response.totalTime()).isEqualTo(90);
	}

	@Test
	void getAllReturnsFilteredByExamStage() {
		ExamMaster exam = buildEntity(1L, "Exam 1", "Tier 1", 60, 100);
		when(examMasterRepository.findByExamStageIgnoreCase("Tier 1")).thenReturn(List.of(exam));

		List<ExamMasterResponse> results = examMasterService.getAll(" Tier 1 ");

		assertThat(results).hasSize(1);
		assertThat(results.get(0).examStage()).isEqualTo("Tier 1");
	}

	private ExamMaster buildEntity(long id, String examName, String examStage, int totalTime, int totalMarks) {
		Instant now = Instant.now();
		ExamMaster entity = new ExamMaster();
		entity.setId(id);
		entity.setExamName(examName);
		entity.setExamStage(examStage);
		entity.setDescription("Full mock");
		entity.setSections("[\"Quant\",\"English\"]");
		entity.setMarks("{\"Quant\":50,\"English\":50}");
		entity.setTime("{\"Quant\":30,\"English\":30}");
		entity.setTotalTime(totalTime);
		entity.setTotalMarks(totalMarks);
		entity.setCreatedAt(now);
		entity.setUpdatedAt(now);
		entity.setCreatedBy("alice");
		entity.setUpdatedBy("alice");
		return entity;
	}
}
