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

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class QuestionBankServiceImpl implements QuestionBankService {

	private final QuestionBankRepository questionBankRepository;
	private final ObjectMapper objectMapper;

	@Override
	@Transactional
	public QuestionBankResponse save(QuestionBankRequest request) {
		QuestionBank entity;
		if (request.id() > 0) {
			entity = findEntityById(request.id());
		} else {
			entity = new QuestionBank();
		}
		entity.setAnswer(request.answer());
		entity.setCategory(request.category());
		entity.setChoices(objectMapper.writeValueAsString(request.choices()));
		entity.setExplaination(request.explaination());
		entity.setId(request.id());
		entity.setQuestion(request.question());
		entity.setSubCategory(request.subCategory());
		return toResponse(questionBankRepository.save(entity));
	}

	@Override
	@Transactional(readOnly = true)
	public QuestionBankResponse getById(Long id) {
		return toResponse(findEntityById(id));
	}

	@Override
	@Transactional(readOnly = true)
	public List<QuestionBankResponse> getAll(String category, String subCategory) {
		boolean hasCategory = StringUtils.hasText(category);
		boolean hasSubCategory = StringUtils.hasText(subCategory);

		List<QuestionBank> entities;
		if (hasCategory && hasSubCategory) {
			entities = questionBankRepository.findByCategoryIgnoreCaseAndSubCategoryIgnoreCase(category.trim(),
					subCategory.trim());
		} else if (hasCategory) {
			entities = questionBankRepository.findByCategoryIgnoreCase(category.trim());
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

	private QuestionBankResponse toResponse(QuestionBank entity) {
		return new QuestionBankResponse(entity.getId(), entity.getQuestion(),
				objectMapper.readValue(entity.getChoices(), new TypeReference<>() {
				}), entity.getAnswer(), entity.getExplaination(), entity.getCategory(), entity.getSubCategory());
	}
}
