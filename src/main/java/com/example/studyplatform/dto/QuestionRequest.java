package com.example.studyplatform.dto;

import com.example.studyplatform.constant.QuestionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** DTO запроса вопроса */
public record QuestionRequest(
    @NotBlank(message = "Text is required")
        @Size(max = 1000, message = "Text must be at most 1000 characters")
        String text,
    @NotNull(message = "Type is required") QuestionType type,
    @NotNull(message = "Quiz id is required") Long quizId) {}
