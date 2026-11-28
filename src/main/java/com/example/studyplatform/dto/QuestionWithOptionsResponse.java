package com.example.studyplatform.dto;

import com.example.studyplatform.constant.QuestionType;
import java.util.List;

/** DTO вопроса с вариантами ответа (для полного ответа теста) */
public record QuestionWithOptionsResponse(
    Long id, String text, QuestionType type, List<AnswerOptionResponse> options) {}
