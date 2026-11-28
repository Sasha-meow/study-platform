package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.CourseReviewRequest;
import com.example.studyplatform.dto.CourseReviewResponse;
import com.example.studyplatform.entity.CourseReview;
import com.example.studyplatform.entity.User;
import org.springframework.stereotype.Component;

/** Маппер отзыва о курсе */
@Component
public class CourseReviewMapper {

  public CourseReview toEntity(CourseReviewRequest request) {
    CourseReview entity = new CourseReview();
    entity.setRating(request.rating());
    entity.setComment(request.comment());

    User student = new User();
    student.setId(request.studentId());
    entity.setStudent(student);

    return entity;
  }

  public CourseReviewResponse toResponse(CourseReview entity) {
    return new CourseReviewResponse(
        entity.getId(),
        entity.getCourse().getId(),
        entity.getCourse().getTitle(),
        entity.getStudent().getId(),
        entity.getStudent().getName(),
        entity.getRating(),
        entity.getComment(),
        entity.getCreatedAt());
  }
}
