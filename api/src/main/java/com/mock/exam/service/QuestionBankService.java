package com.mock.exam.service;

import com.mock.exam.dto.QuestionBankRequest;
import com.mock.exam.dto.QuestionBankResponse;
import java.util.List;

public interface QuestionBankService {

	QuestionBankResponse save(QuestionBankRequest request);

	QuestionBankResponse getById(Long id);

	List<QuestionBankResponse> getAll(String category, String subCategory);
}
