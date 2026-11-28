package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.QuizSubmissionResponse;
import com.example.studyplatform.entity.QuizSubmission;
import org.springframework.stereotype.Component;

/** Маппер результата теста */
@Component
public class QuizSubmissionMapper {

  public QuizSubmissionResponse toResponse(QuizSubmission entity) {
    return new QuizSubmissionResponse(
        entity.getId(),
        entity.getQuiz().getId(),
        entity.getQuiz().getTitle(),
        entity.getStudent().getId(),
        entity.getStudent().getName(),
        entity.getScore(),
        entity.getCreatedAt());
  }
}
