package com.mock.exam.service;

import com.mock.exam.dto.ExamMasterRequest;
import com.mock.exam.dto.ExamMasterResponse;
import java.util.List;

/**
 * Service contract for managing {@link com.mock.exam.model.ExamMaster} records.
 */
public interface ExamMasterService {

	ExamMasterResponse save(ExamMasterRequest request);

	ExamMasterResponse getById(Long id);

	ExamMasterResponse update(Long id, ExamMasterRequest request);

	List<ExamMasterResponse> getAll(String examStage);
}
