package com.example.studyplatform.dto;

import com.example.studyplatform.constant.QuestionType;

/** DTO ответа вопроса */
public record QuestionResponse(Long id, String text, QuestionType type, Long quizId) {}
