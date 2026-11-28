package com.example.studyplatform.dto;

import java.util.List;

/** DTO краткой информации о модуле */
public record ModuleSummaryResponse(
    Long id, String title, Integer orderIndex, List<LessonSummaryResponse> lessons) {}
