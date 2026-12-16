package com.mock.exam.repository;

import com.mock.exam.model.MockTestLogs;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link MockTestLogs} persistence operations.
 */
public interface MockTestLogsRepository extends JpaRepository<MockTestLogs, Long> {

	List<MockTestLogs> findByUserId(long userId);

	List<MockTestLogs> findByExamId(long examId);

	List<MockTestLogs> findByUserIdAndExamId(long userId, long examId);
}
