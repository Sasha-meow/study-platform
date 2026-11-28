package com.example.studyplatform.service;

import com.example.studyplatform.entity.Profile;
import com.example.studyplatform.entity.User;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис профилей */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProfileService {
  private final ProfileRepository profileRepository;
  private final UserService userService;

  public Profile findByUserId(Long userId) {
    return profileRepository
        .findByUserId(userId)
        .orElseThrow(
            () -> new ResourceNotFoundException("Profile for user " + userId + " not found"));
  }

  @Transactional
  public Profile create(Long userId, Profile profile) {
    User user = userService.findById(userId);
    if (profileRepository.existsByUserId(userId)) {
      throw new BusinessException("Profile for user " + userId + " already exists");
    }
    profile.setUser(user);
    return profileRepository.save(profile);
  }

  @Transactional
  public Profile update(Long userId, Profile patch) {
    Profile existing = findByUserId(userId);
    existing.setBio(patch.getBio());
    existing.setAvatarUrl(patch.getAvatarUrl());
    existing.setPhone(patch.getPhone());
    return profileRepository.save(existing);
  }

  @Transactional
  public void delete(Long userId) {
    Profile existing = findByUserId(userId);
    profileRepository.delete(existing);
  }
}
