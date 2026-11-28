package com.example.studyplatform.dto;

import com.example.studyplatform.constant.EnrollmentStatus;
import java.time.LocalDateTime;

/** DTO ответа записи на курс */
public record EnrollmentResponse(
    Long id,
    Long studentId,
    String studentName,
    Long courseId,
    String courseTitle,
    EnrollmentStatus status,
    LocalDateTime createdAt) {}
