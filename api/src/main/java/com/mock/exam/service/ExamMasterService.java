package com.mock.exam.service;

import com.mock.exam.dto.ExamMasterRequest;
import com.mock.exam.dto.ExamMasterResponse;
import com.mock.exam.model.ExamMaster;

import java.util.List;

public interface ExamMasterService {

	ExamMasterResponse getById(Long id);

	List<ExamMasterResponse> getAll();

	ExamMaster saveAndUpdate(ExamMasterRequest request);
}
