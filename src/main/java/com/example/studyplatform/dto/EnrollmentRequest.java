package com.example.studyplatform.dto;

import jakarta.validation.constraints.NotNull;

/** DTO запроса записи на курс */
public record EnrollmentRequest(
    @NotNull(message = "Student id is required") Long studentId,
    @NotNull(message = "Course id is required") Long courseId) {}
