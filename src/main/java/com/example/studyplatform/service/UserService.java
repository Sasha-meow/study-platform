package com.example.studyplatform.service;

import com.example.studyplatform.entity.User;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис пользователей */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
  private final UserRepository userRepository;

  public User findById(Long id) {
    return userRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
  }

  public List<User> findAll() {
    return userRepository.findAll();
  }

  @Transactional
  public User create(User user) {
    String email = user.getEmail();
    if (userRepository.existsByEmail(email)) {
      throw new BusinessException("User with email " + email + " already exists");
    }

    return userRepository.save(user);
  }

  @Transactional
  public User update(Long id, User user) {
    User currentUser = findById(id);
    String newEmail = user.getEmail();
    if (!currentUser.getEmail().equals(newEmail) && userRepository.existsByEmail(newEmail)) {
      throw new BusinessException("Email " + newEmail + " already taken");
    }
    currentUser.setEmail(newEmail);
    currentUser.setName(user.getName());
    currentUser.setRole(user.getRole());
    return userRepository.save(currentUser);
  }
}
