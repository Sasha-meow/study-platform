package com.example.studyplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** DTO запроса модуля */
public record ModuleRequest(
    @NotBlank(message = "Title is required")
        @Size(max = 200, message = "Title must be at most 200 characters")
        String title,
    @NotNull(message = "Order index is required") Integer orderIndex,
    @Size(max = 1000, message = "Description must be at most 1000 characters") String description,
    @NotNull(message = "Course id is required") Long courseId) {}
