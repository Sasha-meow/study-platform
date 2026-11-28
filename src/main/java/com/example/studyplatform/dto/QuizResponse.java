package com.example.studyplatform.dto;

import java.time.LocalDateTime;

/** DTO ответа теста (краткий) */
public record QuizResponse(
    Long id,
    String title,
    Integer timeLimit,
    Long moduleId,
    String moduleTitle,
    LocalDateTime createdAt) {}
