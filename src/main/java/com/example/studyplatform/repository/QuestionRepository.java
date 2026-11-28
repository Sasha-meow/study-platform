package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Question;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория вопросов теста */
public interface QuestionRepository extends JpaRepository<Question, Long> {

  List<Question> findByQuizId(Long quizId);
}
