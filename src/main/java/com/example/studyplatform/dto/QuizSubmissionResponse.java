package com.example.studyplatform.dto;

import java.time.LocalDateTime;

/** DTO ответа результата теста */
public record QuizSubmissionResponse(
    Long id,
    Long quizId,
    String quizTitle,
    Long studentId,
    String studentName,
    Integer score,
    LocalDateTime createdAt) {}
