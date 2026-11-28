package com.example.studyplatform.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** DTO запроса отзыва о курсе */
public record CourseReviewRequest(
    @NotNull(message = "Student id is required") Long studentId,
    @NotNull(message = "Rating is required")
        @Min(value = 1, message = "Rating must be at least 1")
        @Max(value = 5, message = "Rating must be at most 5")
        Integer rating,
    @Size(max = 2000, message = "Comment must be at most 2000 characters") String comment) {}
