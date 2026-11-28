package com.example.studyplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/** DTO запроса задания */
public record AssignmentRequest(
    @NotBlank(message = "Title is required")
        @Size(max = 200, message = "Title must be at most 200 characters")
        String title,
    @Size(max = 2000, message = "Description must be at most 2000 characters") String description,
    LocalDateTime dueDate,
    @NotNull(message = "Max score is required") Integer maxScore,
    @NotNull(message = "Lesson id is required") Long lessonId) {}
