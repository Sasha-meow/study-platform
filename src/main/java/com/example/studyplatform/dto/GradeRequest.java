package com.example.studyplatform.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** DTO запроса оценки решения */
public record GradeRequest(
    @NotNull(message = "Score is required") @Min(value = 0, message = "Score must be non-negative")
        Integer score,
    @Size(max = 2000, message = "Feedback must be at most 2000 characters") String feedback) {}
