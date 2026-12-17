package com.mock.exam.service.impl;

import com.mock.exam.dto.ExamMasterRequest;
import com.mock.exam.dto.ExamMasterResponse;
import com.mock.exam.exception.ResourceNotFoundException;
import com.mock.exam.model.ExamMaster;
import com.mock.exam.repository.ExamMasterRepository;
import com.mock.exam.service.ExamMasterService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExamMasterServiceImpl implements ExamMasterService {

	private final ExamMasterRepository examMasterRepository;
	private final ObjectMapper objectMapper;

	public ExamMaster saveAndUpdate(ExamMasterRequest request) {
		try {
			ExamMaster entity;
			if (request.id() > 0) {
				entity = findEntityById(request.id());
			} else {
				entity = new ExamMaster();
			}
			entity.setId(request.id());
			entity.setDescription(request.description());
			entity.setExamName(request.examName());
			entity.setExamStage(request.examStage());
			entity.setSections(objectMapper.writeValueAsString(request.sections()));
			entity.setMarks(objectMapper.writeValueAsString(request.marks()));
			entity.setTime(objectMapper.writeValueAsString(request.time()));
			entity.setTotalTime(request.totalTime());
			entity.setTotalMarks(request.totalMarks());
			return examMasterRepository.save(entity);
		} catch (Exception e) {
			log.error("Failed to save exam master details. request={}", request, e);
			throw new RuntimeException("Failed to save exam master details.");
		}
	}

	@Override
	@Transactional(readOnly = true)
	public ExamMasterResponse getById(Long id) {
		return toResponse(findEntityById(id));
	}

	@Override
	@Transactional(readOnly = true)
	public List<ExamMasterResponse> getAll() {
		List<ExamMaster> entities = examMasterRepository.findAll();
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
		entity.setSections(
				ServiceValidationHelper.validateOptionalJson(request.sections().toString(), "sections", objectMapper));
		entity.setMarks(
				ServiceValidationHelper.validateOptionalJson(request.marks().toString(), "marks", objectMapper));
		entity.setTime(ServiceValidationHelper.validateOptionalJson(request.time().toString(), "time", objectMapper));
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
				entity.getTotalMarks());
	}
}
