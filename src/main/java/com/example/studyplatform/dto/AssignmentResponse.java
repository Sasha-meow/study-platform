package com.example.studyplatform.dto;

import java.time.LocalDateTime;

/** DTO ответа задания */
public record AssignmentResponse(
    Long id,
    String title,
    String description,
    LocalDateTime dueDate,
    Integer maxScore,
    Long lessonId,
    String lessonTitle,
    LocalDateTime createdAt) {}
