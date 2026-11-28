package com.example.studyplatform.dto;

import java.time.LocalDateTime;

/** DTO ответа курса (краткий) */
public record CourseResponse(
    Long id,
    String title,
    String description,
    String duration,
    Long categoryId,
    String categoryName,
    Long teacherId,
    String teacherName,
    LocalDateTime createdAt) {}
