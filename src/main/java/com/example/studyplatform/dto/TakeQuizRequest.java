package com.example.studyplatform.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.Map;

/** DTO запроса прохождения теста */
public record TakeQuizRequest(
    @NotNull(message = "Student id is required") Long studentId,
    @NotNull(message = "Answers are required") Map<Long, List<Long>> answers) {}
