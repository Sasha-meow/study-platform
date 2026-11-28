package com.example.studyplatform.dto;

/** DTO ответа модуля */
public record ModuleResponse(
    Long id, String title, Integer orderIndex, String description, Long courseId) {}
