package com.example.studyplatform.dto;

import java.time.LocalDateTime;

/** DTO ответа с ошибкой */
public record ErrorResponse(LocalDateTime timestamp, int status, String error, String message) {}
