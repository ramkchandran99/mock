package com.mock.exam.repository;

import com.mock.exam.model.QuestionBank;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link QuestionBank} persistence operations.
 */
public interface QuestionBankRepository extends JpaRepository<QuestionBank, Long> {

	List<QuestionBank> findByCategoryIgnoreCase(String category);

	List<QuestionBank> findBySubCategoryIgnoreCase(String subCategory);

	List<QuestionBank> findByCategoryIgnoreCaseAndSubCategoryIgnoreCase(String category, String subCategory);
}
