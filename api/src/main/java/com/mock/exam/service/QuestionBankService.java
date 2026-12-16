package com.mock.exam.service;

import com.mock.exam.dto.QuestionBankRequest;
import com.mock.exam.dto.QuestionBankResponse;
import java.util.List;

/**
 * Service contract for managing {@link com.mock.exam.model.QuestionBank} records.
 */
public interface QuestionBankService {

	QuestionBankResponse save(QuestionBankRequest request);

	QuestionBankResponse getById(Long id);

	QuestionBankResponse update(Long id, QuestionBankRequest request);

	List<QuestionBankResponse> getAll(String category, String subCategory);
}
