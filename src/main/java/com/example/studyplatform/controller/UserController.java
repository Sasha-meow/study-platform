package com.example.studyplatform.controller;

import com.example.studyplatform.dto.*;
import com.example.studyplatform.mapper.ProfileMapper;
import com.example.studyplatform.mapper.UserMapper;
import com.example.studyplatform.service.ProfileService;
import com.example.studyplatform.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер пользователей и профилей */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "Platform users and their profiles")
public class UserController {

  private final UserService userService;
  private final ProfileService profileService;
  private final UserMapper userMapper;
  private final ProfileMapper profileMapper;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create user")
  public UserResponse create(@Valid @RequestBody UserRequest request) {
    return userMapper.toResponse(userService.create(userMapper.toEntity(request)));
  }

  @GetMapping
  @Operation(summary = "List all users")
  public List<UserResponse> findAll() {
    return userService.findAll().stream().map(userMapper::toResponse).toList();
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get user by id")
  public UserResponse findById(@PathVariable Long id) {
    return userMapper.toResponse(userService.findById(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update user")
  public UserResponse update(@PathVariable Long id, @Valid @RequestBody UserRequest request) {
    return userMapper.toResponse(userService.update(id, userMapper.toEntity(request)));
  }

  @GetMapping("/{id}/profile")
  @Operation(summary = "Get user profile")
  public ProfileResponse getProfile(@PathVariable Long id) {
    return profileMapper.toResponse(profileService.findByUserId(id));
  }

  @PostMapping("/{id}/profile")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create user profile")
  public ProfileResponse createProfile(
      @PathVariable Long id, @Valid @RequestBody ProfileRequest request) {
    return profileMapper.toResponse(profileService.create(id, profileMapper.toEntity(request)));
  }

  @PutMapping("/{id}/profile")
  @Operation(summary = "Update user profile")
  public ProfileResponse updateProfile(
      @PathVariable Long id, @Valid @RequestBody ProfileRequest request) {
    return profileMapper.toResponse(profileService.update(id, profileMapper.toEntity(request)));
  }

  @DeleteMapping("/{id}/profile")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete user profile")
  public void deleteProfile(@PathVariable Long id) {
    profileService.delete(id);
  }
}
