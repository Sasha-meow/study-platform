package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.UserRequest;
import com.example.studyplatform.dto.UserResponse;
import com.example.studyplatform.entity.User;
import org.springframework.stereotype.Component;

/** Маппер пользователя */
@Component
public class UserMapper {
  public User toEntity(UserRequest request) {
    User user = new User();
    user.setName(request.name());
    user.setEmail(request.email());
    user.setRole(request.role());
    return user;
  }

  public UserResponse toResponse(User user) {
    return new UserResponse(
        user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getCreatedAt());
  }
}
