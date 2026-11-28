package com.example.studyplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** DTO запроса варианта ответа */
public record AnswerOptionRequest(
    @NotBlank(message = "Text is required")
        @Size(max = 500, message = "Text must be at most 500 characters")
        String text,
    @NotNull(message = "isCorrect is required") Boolean isCorrect,
    @NotNull(message = "Question id is required") Long questionId) {}
