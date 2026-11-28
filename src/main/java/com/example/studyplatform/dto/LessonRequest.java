package com.example.studyplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** DTO запроса урока */
public record LessonRequest(
    @NotBlank(message = "Title is required")
        @Size(max = 200, message = "Title must be at most 200 characters")
        String title,
    @Size(max = 5000, message = "Content must be at most 5000 characters") String content,
    @Size(max = 500, message = "Video URL must be at most 500 characters") String videoUrl,
    @NotNull(message = "Module id is required") Long moduleId) {}
