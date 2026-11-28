package com.example.studyplatform.dto;

import jakarta.validation.constraints.Size;

/** DTO запроса профиля */
public record ProfileRequest(
    @Size(max = 1000, message = "Bio must be at most 1000 characters") String bio,
    @Size(max = 500, message = "Avatar URL must be at most 500 characters") String avatarUrl,
    @Size(max = 50, message = "Phone must be at most 50 characters") String phone) {}
