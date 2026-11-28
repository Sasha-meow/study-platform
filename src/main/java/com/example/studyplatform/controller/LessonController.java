package com.example.studyplatform.controller;

import com.example.studyplatform.dto.LessonRequest;
import com.example.studyplatform.dto.LessonResponse;
import com.example.studyplatform.mapper.LessonMapper;
import com.example.studyplatform.service.LessonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер уроков */
@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
@Tag(name = "Lessons", description = "Lessons within course modules")
public class LessonController {

  private final LessonService lessonService;
  private final LessonMapper lessonMapper;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create lesson in module")
  public LessonResponse create(@Valid @RequestBody LessonRequest request) {
    return lessonMapper.toResponse(
        lessonService.create(lessonMapper.toEntity(request), request.moduleId()));
  }

  @GetMapping
  @Operation(summary = "List all lessons, optionally filtered by moduleId")
  public List<LessonResponse> findAll(@RequestParam(required = false) Long moduleId) {
    List<com.example.studyplatform.entity.Lesson> lessons =
        (moduleId != null) ? lessonService.findByModuleId(moduleId) : lessonService.findAll();
    return lessons.stream().map(lessonMapper::toResponse).toList();
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get lesson by id")
  public LessonResponse findById(@PathVariable Long id) {
    return lessonMapper.toResponse(lessonService.findById(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update lesson")
  public LessonResponse update(@PathVariable Long id, @Valid @RequestBody LessonRequest request) {
    return lessonMapper.toResponse(
        lessonService.update(id, lessonMapper.toEntity(request), request.moduleId()));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete lesson")
  public void delete(@PathVariable Long id) {
    lessonService.delete(id);
  }
}
