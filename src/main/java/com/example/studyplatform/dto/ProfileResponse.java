package com.example.studyplatform.dto;

import java.time.LocalDateTime;

/** DTO ответа профиля */
public record ProfileResponse(
    Long id, String bio, String avatarUrl, String phone, Long userId, LocalDateTime createdAt) {}
