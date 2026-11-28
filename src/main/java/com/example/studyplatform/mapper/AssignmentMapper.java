package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.AssignmentRequest;
import com.example.studyplatform.dto.AssignmentResponse;
import com.example.studyplatform.entity.Assignment;
import org.springframework.stereotype.Component;

/** Маппер задания */
@Component
public class AssignmentMapper {

  public Assignment toEntity(AssignmentRequest request) {
    Assignment entity = new Assignment();
    entity.setTitle(request.title());
    entity.setDescription(request.description());
    entity.setDueDate(request.dueDate());
    entity.setMaxScore(request.maxScore());
    return entity;
  }

  public AssignmentResponse toResponse(Assignment entity) {
    return new AssignmentResponse(
        entity.getId(),
        entity.getTitle(),
        entity.getDescription(),
        entity.getDueDate(),
        entity.getMaxScore(),
        entity.getLesson().getId(),
        entity.getLesson().getTitle(),
        entity.getCreatedAt());
  }
}
