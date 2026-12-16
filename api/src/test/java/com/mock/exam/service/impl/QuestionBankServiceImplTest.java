package com.mock.exam.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.mock.exam.dto.QuestionBankRequest;
import com.mock.exam.dto.QuestionBankResponse;
import com.mock.exam.exception.InvalidRequestException;
import com.mock.exam.exception.ResourceNotFoundException;
import com.mock.exam.model.QuestionBank;
import com.mock.exam.repository.QuestionBankRepository;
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
class QuestionBankServiceImplTest {

	@Mock
	private QuestionBankRepository questionBankRepository;

	@Spy
	private ObjectMapper objectMapper = new ObjectMapper();

	@InjectMocks
	private QuestionBankServiceImpl questionBankService;

	@Test
	void savePersistsValidQuestionBank() {
		QuestionBankRequest request = new QuestionBankRequest(
			" What is 2+2? ",
			"[\"2\",\"3\",\"4\",\"5\"]",
			" 4 ",
			" Basic addition ",
			" Math ",
			" Arithmetic "
		);

		QuestionBank saved = buildEntity(1L, "What is 2+2?", "[\"2\",\"3\",\"4\",\"5\"]", "4", "Math", "Arithmetic");
		when(questionBankRepository.save(any(QuestionBank.class))).thenReturn(saved);

		QuestionBankResponse response = questionBankService.save(request);

		assertThat(response.id()).isEqualTo(1L);
		assertThat(response.question()).isEqualTo("What is 2+2?");
		assertThat(response.answer()).isEqualTo("4");
		assertThat(response.category()).isEqualTo("Math");
		verify(questionBankRepository).save(any(QuestionBank.class));
	}

	@Test
	void saveThrowsInvalidRequestWhenChoicesIsNotValidJson() {
		QuestionBankRequest request = new QuestionBankRequest(
			"What is 2+2?",
			"not-json",
			"4",
			null,
			"Math",
			null
		);

		assertThatThrownBy(() -> questionBankService.save(request))
			.isInstanceOf(InvalidRequestException.class)
			.hasMessageContaining("choices");
	}

	@Test
	void getByIdReturnsQuestionWhenFound() {
		QuestionBank entity = buildEntity(10L, "Capital of India?", "[\"Delhi\",\"Mumbai\"]", "Delhi", "GK", "Geography");
		when(questionBankRepository.findById(10L)).thenReturn(Optional.of(entity));

		QuestionBankResponse response = questionBankService.getById(10L);

		assertThat(response.id()).isEqualTo(10L);
		assertThat(response.question()).isEqualTo("Capital of India?");
	}

	@Test
	void getByIdThrowsResourceNotFoundWhenMissing() {
		when(questionBankRepository.findById(99L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> questionBankService.getById(99L))
			.isInstanceOf(ResourceNotFoundException.class);
	}

	@Test
	void updateModifiesExistingQuestion() {
		QuestionBank existing = buildEntity(5L, "Old Q", "[\"A\",\"B\"]", "A", "Cat", "Sub");
		when(questionBankRepository.findById(5L)).thenReturn(Optional.of(existing));
		when(questionBankRepository.save(any(QuestionBank.class))).thenAnswer(inv -> inv.getArgument(0));

		QuestionBankRequest updateRequest = new QuestionBankRequest(
			"New Q",
			"[\"C\",\"D\"]",
			"C",
			"Updated explanation",
			"NewCat",
			"NewSub"
		);

		QuestionBankResponse response = questionBankService.update(5L, updateRequest);

		assertThat(response.id()).isEqualTo(5L);
		assertThat(response.question()).isEqualTo("New Q");
		assertThat(response.answer()).isEqualTo("C");
		assertThat(response.category()).isEqualTo("NewCat");
	}

	@Test
	void getAllFiltersByCategoryAndSubCategory() {
		QuestionBank q1 = buildEntity(1L, "Q1", "[\"A\"]", "A", "Math", "Algebra");
		when(questionBankRepository.findByCategoryIgnoreCaseAndSubCategoryIgnoreCase("Math", "Algebra"))
			.thenReturn(List.of(q1));

		List<QuestionBankResponse> results = questionBankService.getAll(" Math ", " Algebra ");

		assertThat(results).hasSize(1);
		assertThat(results.get(0).id()).isEqualTo(1L);
	}

	private QuestionBank buildEntity(
		long id,
		String question,
		String choices,
		String answer,
		String category,
		String subCategory
	) {
		Instant now = Instant.now();
		QuestionBank entity = new QuestionBank();
		entity.setId(id);
		entity.setQuestion(question);
		entity.setChoices(choices);
		entity.setAnswer(answer);
		entity.setExplaination("Explanation");
		entity.setCategory(category);
		entity.setSubCategory(subCategory);
		entity.setCreatedAt(now);
		entity.setUpdatedAt(now);
		entity.setCreatedBy("alice");
		entity.setUpdatedBy("alice");
		return entity;
	}
}
