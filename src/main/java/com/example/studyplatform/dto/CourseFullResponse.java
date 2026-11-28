package com.example.studyplatform.dto;

import java.time.LocalDateTime;
import java.util.List;

/** DTO полного ответа курса (с модулями и уроками) */
public record CourseFullResponse(
    Long id,
    String title,
    String description,
    String duration,
    Long categoryId,
    String categoryName,
    Long teacherId,
    String teacherName,
    List<ModuleSummaryResponse> modules,
    LocalDateTime createdAt) {}
