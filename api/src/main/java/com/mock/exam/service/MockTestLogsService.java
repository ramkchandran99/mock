package com.mock.exam.service;

import com.mock.exam.dto.MockTestLogsRequest;
import com.mock.exam.dto.MockTestLogsResponse;
import java.util.List;

/**
 * Service contract for managing {@link com.mock.exam.model.MockTestLogs} records.
 */
public interface MockTestLogsService {

	MockTestLogsResponse save(MockTestLogsRequest request);

	MockTestLogsResponse getById(Long id);

	MockTestLogsResponse update(Long id, MockTestLogsRequest request);

	List<MockTestLogsResponse> getAll(Long userId, Long examId);
}
