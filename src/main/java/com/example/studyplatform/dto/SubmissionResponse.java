package com.example.studyplatform.dto;

import java.time.LocalDateTime;

/** DTO ответа решения */
public record SubmissionResponse(
    Long id,
    Long assignmentId,
    String assignmentTitle,
    Long studentId,
    String studentName,
    String content,
    Integer score,
    String feedback,
    LocalDateTime createdAt) {}
