package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Quiz;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория тестов */
public interface QuizRepository extends JpaRepository<Quiz, Long> {

  Optional<Quiz> findByModuleId(Long moduleId);

  boolean existsByModuleId(Long moduleId);
}
