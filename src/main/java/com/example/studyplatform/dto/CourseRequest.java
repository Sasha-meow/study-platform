package com.example.studyplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** DTO запроса курса */
public record CourseRequest(
    @NotBlank(message = "Title is required")
        @Size(max = 200, message = "Title must be at most 200 characters")
        String title,
    @Size(max = 2000, message = "Description must be at most 2000 characters") String description,
    @Size(max = 50, message = "Duration must be at most 50 characters") String duration,
    @NotNull(message = "Category id is required") Long categoryId,
    @NotNull(message = "Teacher id is required") Long teacherId) {}
