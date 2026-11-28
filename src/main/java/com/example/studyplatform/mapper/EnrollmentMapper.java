package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.EnrollmentResponse;
import com.example.studyplatform.entity.Enrollment;
import org.springframework.stereotype.Component;

/** Маппер записи на курс */
@Component
public class EnrollmentMapper {

  public EnrollmentResponse toResponse(Enrollment entity) {
    return new EnrollmentResponse(
        entity.getId(),
        entity.getStudent().getId(),
        entity.getStudent().getName(),
        entity.getCourse().getId(),
        entity.getCourse().getTitle(),
        entity.getStatus(),
        entity.getCreatedAt());
  }
}
