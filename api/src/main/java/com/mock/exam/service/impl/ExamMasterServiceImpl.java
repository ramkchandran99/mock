package com.mock.exam.service.impl;

import com.mock.exam.dto.ExamMasterRequest;
import com.mock.exam.dto.ExamMasterResponse;
import com.mock.exam.exception.ResourceNotFoundException;
import com.mock.exam.model.ExamMaster;
import com.mock.exam.repository.ExamMasterRepository;
import com.mock.exam.service.ExamMasterService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import tools.jackson.databind.ObjectMapper;

/**
 * Default implementation of {@link ExamMasterService} backed by JPA.
 */
@Service
@RequiredArgsConstructor
public class ExamMasterServiceImpl implements ExamMasterService {

	private final ExamMasterRepository examMasterRepository;
	private final ObjectMapper objectMapper;

	@Override
	@Transactional
	public ExamMasterResponse save(ExamMasterRequest request) {
		ExamMaster entity = new ExamMaster();
		applyRequest(entity, request);
		return toResponse(examMasterRepository.save(entity));
	}

	@Override
	@Transactional(readOnly = true)
	public ExamMasterResponse getById(Long id) {
		return toResponse(findEntityById(id));
	}

	@Override
	@Transactional
	public ExamMasterResponse update(Long id, ExamMasterRequest request) {
		ExamMaster existing = findEntityById(id);
		applyRequest(existing, request);
		return toResponse(examMasterRepository.save(existing));
	}

	@Override
	@Transactional(readOnly = true)
	public List<ExamMasterResponse> getAll(String examStage) {
		List<ExamMaster> entities = StringUtils.hasText(examStage)
			? examMasterRepository.findByExamStageIgnoreCase(examStage.trim())
			: examMasterRepository.findAll();

		return entities.stream().map(this::toResponse).toList();
	}

	private ExamMaster findEntityById(Long id) {
		long validId = ServiceValidationHelper.requirePositiveId(id, "ExamMaster ID");
		return examMasterRepository.findById(validId)
			.orElseThrow(() -> new ResourceNotFoundException("ExamMaster not found with id: " + validId));
	}

	private void applyRequest(ExamMaster entity, ExamMasterRequest request) {
		ServiceValidationHelper.requireNonNullRequest(request, "ExamMaster request");
		entity.setExamName(ServiceValidationHelper.requireNonBlank(request.examName(), "examName"));
		entity.setExamStage(ServiceValidationHelper.trimToNull(request.examStage()));
		entity.setDescription(ServiceValidationHelper.trimToNull(request.description()));
		entity.setSections(ServiceValidationHelper.validateOptionalJson(request.sections(), "sections", objectMapper));
		entity.setMarks(ServiceValidationHelper.validateOptionalJson(request.marks(), "marks", objectMapper));
		entity.setTime(ServiceValidationHelper.validateOptionalJson(request.time(), "time", objectMapper));
		entity.setTotalTime(ServiceValidationHelper.nonNegativeOrZero(request.totalTime(), "totalTime"));
		entity.setTotalMarks(ServiceValidationHelper.nonNegativeOrZero(request.totalMarks(), "totalMarks"));
	}

	private ExamMasterResponse toResponse(ExamMaster entity) {
		return new ExamMasterResponse(
			entity.getId(),
			entity.getExamName(),
			entity.getExamStage(),
			entity.getDescription(),
			entity.getSections(),
			entity.getMarks(),
			entity.getTime(),
			entity.getTotalTime(),
			entity.getTotalMarks(),
			entity.getCreatedAt(),
			entity.getUpdatedAt(),
			entity.getCreatedBy(),
			entity.getUpdatedBy()
		);
	}
}
