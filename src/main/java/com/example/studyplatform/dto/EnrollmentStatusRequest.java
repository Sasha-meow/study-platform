package com.example.studyplatform.dto;

import com.example.studyplatform.constant.EnrollmentStatus;
import jakarta.validation.constraints.NotNull;

/** DTO запроса изменения статуса записи */
public record EnrollmentStatusRequest(
    @NotNull(message = "Status is required") EnrollmentStatus status) {}
