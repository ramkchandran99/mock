package com.mock.exam.repository;

import com.mock.exam.model.ExamMaster;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link ExamMaster} persistence operations.
 */
public interface ExamMasterRepository extends JpaRepository<ExamMaster, Long> {

	List<ExamMaster> findByExamStageIgnoreCase(String examStage);
}
