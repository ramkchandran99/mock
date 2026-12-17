package com.mock.exam.repository;

import com.mock.exam.model.ExamMaster;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamMasterRepository extends JpaRepository<ExamMaster, Long> {
	
}