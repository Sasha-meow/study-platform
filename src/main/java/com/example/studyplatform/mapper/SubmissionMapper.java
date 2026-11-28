package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.SubmissionResponse;
import com.example.studyplatform.entity.Submission;
import org.springframework.stereotype.Component;

/** Маппер решения */
@Component
public class SubmissionMapper {

  public SubmissionResponse toResponse(Submission entity) {
    return new SubmissionResponse(
        entity.getId(),
        entity.getAssignment().getId(),
        entity.getAssignment().getTitle(),
        entity.getStudent().getId(),
        entity.getStudent().getName(),
        entity.getContent(),
        entity.getScore(),
        entity.getFeedback(),
        entity.getCreatedAt());
  }
}
