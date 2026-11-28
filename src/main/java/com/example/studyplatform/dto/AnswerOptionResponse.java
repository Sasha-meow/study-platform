package com.example.studyplatform.dto;

/** DTO ответа варианта ответа */
public record AnswerOptionResponse(Long id, String text, Boolean isCorrect, Long questionId) {}
