package com.example.studyplatform.repository;

import com.example.studyplatform.entity.QuizSubmission;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория результатов тестов */
public interface QuizSubmissionRepository extends JpaRepository<QuizSubmission, Long> {

  List<QuizSubmission> findByQuizId(Long quizId);

  List<QuizSubmission> findByStudentId(Long studentId);
}
