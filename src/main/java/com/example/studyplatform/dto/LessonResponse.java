package com.example.studyplatform.dto;

/** DTO ответа урока */
public record LessonResponse(
    Long id, String title, String content, String videoUrl, Long moduleId) {}
