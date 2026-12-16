package com.mock.exam.service.impl;

import com.mock.exam.dto.QuestionBankRequest;
import com.mock.exam.dto.QuestionBankResponse;
import com.mock.exam.exception.ResourceNotFoundException;
import com.mock.exam.model.QuestionBank;
import com.mock.exam.repository.QuestionBankRepository;
import com.mock.exam.service.QuestionBankService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import tools.jackson.databind.ObjectMapper;

/**
 * Default implementation of {@link QuestionBankService} backed by JPA.
 */
@Service
@RequiredArgsConstructor
public class QuestionBankServiceImpl implements QuestionBankService {

	private final QuestionBankRepository questionBankRepository;
	private final ObjectMapper objectMapper;

	@Override
	@Transactional
	public QuestionBankResponse save(QuestionBankRequest request) {
		QuestionBank entity = new QuestionBank();
		applyRequest(entity, request);
		return toResponse(questionBankRepository.save(entity));
	}

	@Override
	@Transactional(readOnly = true)
	public QuestionBankResponse getById(Long id) {
		return toResponse(findEntityById(id));
	}

	@Override
	@Transactional
	public QuestionBankResponse update(Long id, QuestionBankRequest request) {
		QuestionBank existing = findEntityById(id);
		applyRequest(existing, request);
		return toResponse(questionBankRepository.save(existing));
	}

	@Override
	@Transactional(readOnly = true)
	public List<QuestionBankResponse> getAll(String category, String subCategory) {
		boolean hasCategory = StringUtils.hasText(category);
		boolean hasSubCategory = StringUtils.hasText(subCategory);

		List<QuestionBank> entities;
		if (hasCategory && hasSubCategory) {
			entities = questionBankRepository.findByCategoryIgnoreCaseAndSubCategoryIgnoreCase(
				category.trim(),
				subCategory.trim()
			);
		} else if (hasCategory) {
			entities = questionBankRepository.findByCategoryIgnoreCase(category.trim());
		} else if (hasSubCategory) {
			entities = questionBankRepository.findBySubCategoryIgnoreCase(subCategory.trim());
		} else {
			entities = questionBankRepository.findAll();
		}

		return entities.stream().map(this::toResponse).toList();
	}

	private QuestionBank findEntityById(Long id) {
		long validId = ServiceValidationHelper.requirePositiveId(id, "QuestionBank ID");
		return questionBankRepository.findById(validId)
			.orElseThrow(() -> new ResourceNotFoundException("QuestionBank not found with id: " + validId));
	}

	private void applyRequest(QuestionBank entity, QuestionBankRequest request) {
		ServiceValidationHelper.requireNonNullRequest(request, "QuestionBank request");
		entity.setQuestion(ServiceValidationHelper.requireNonBlank(request.question(), "question"));
		entity.setChoices(ServiceValidationHelper.validateOptionalJson(request.choices(), "choices", objectMapper));
		entity.setAnswer(ServiceValidationHelper.requireNonBlank(request.answer(), "answer"));
		entity.setExplaination(ServiceValidationHelper.trimToNull(request.explaination()));
		entity.setCategory(ServiceValidationHelper.trimToNull(request.category()));
		entity.setSubCategory(ServiceValidationHelper.trimToNull(request.subCategory()));
	}

	private QuestionBankResponse toResponse(QuestionBank entity) {
		return new QuestionBankResponse(
			entity.getId(),
			entity.getQuestion(),
			entity.getChoices(),
			entity.getAnswer(),
			entity.getExplaination(),
			entity.getCategory(),
			entity.getSubCategory(),
			entity.getCreatedAt(),
			entity.getUpdatedAt(),
			entity.getCreatedBy(),
			entity.getUpdatedBy()
		);
	}
}
