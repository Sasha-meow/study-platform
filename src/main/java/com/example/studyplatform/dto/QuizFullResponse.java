package com.example.studyplatform.dto;

import java.time.LocalDateTime;
import java.util.List;

/** DTO полного ответа теста (с вопросами и вариантами) */
public record QuizFullResponse(
    Long id,
    String title,
    Integer timeLimit,
    Long moduleId,
    String moduleTitle,
    List<QuestionWithOptionsResponse> questions,
    LocalDateTime createdAt) {}
