package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.ProfileRequest;
import com.example.studyplatform.dto.ProfileResponse;
import com.example.studyplatform.entity.Profile;
import org.springframework.stereotype.Component;

/** Маппер профиля пользователя */
@Component
public class ProfileMapper {
  public Profile toEntity(ProfileRequest request) {
    Profile entity = new Profile();
    entity.setBio(request.bio());
    entity.setAvatarUrl(request.avatarUrl());
    entity.setPhone(request.phone());
    return entity;
  }

  public ProfileResponse toResponse(Profile entity) {
    return new ProfileResponse(
        entity.getId(),
        entity.getBio(),
        entity.getAvatarUrl(),
        entity.getPhone(),
        entity.getUser().getId(),
        entity.getCreatedAt());
  }
}
