package com.example.studyplatform.dto;

import com.example.studyplatform.constant.Role;
import java.time.LocalDateTime;

/** DTO ответа пользователя */
public record UserResponse(
    Long id, String name, String email, Role role, LocalDateTime createdAt) {}
