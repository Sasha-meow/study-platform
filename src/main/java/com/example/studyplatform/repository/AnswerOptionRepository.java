package com.example.studyplatform.repository;

import com.example.studyplatform.entity.AnswerOption;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория вариантов ответа */
public interface AnswerOptionRepository extends JpaRepository<AnswerOption, Long> {

  List<AnswerOption> findByQuestionId(Long questionId);

  List<AnswerOption> findByQuestionIdAndIsCorrectTrue(Long questionId);
}
