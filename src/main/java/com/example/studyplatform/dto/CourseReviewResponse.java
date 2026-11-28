package com.example.studyplatform.dto;

import java.time.LocalDateTime;

/** DTO ответа отзыва о курсе */
public record CourseReviewResponse(
    Long id,
    Long courseId,
    String courseTitle,
    Long studentId,
    String studentName,
    Integer rating,
    String comment,
    LocalDateTime createdAt) {}
