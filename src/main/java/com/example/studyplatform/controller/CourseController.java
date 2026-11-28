package com.example.studyplatform.controller;

import com.example.studyplatform.dto.CourseFullResponse;
import com.example.studyplatform.dto.CourseRequest;
import com.example.studyplatform.dto.CourseResponse;
import com.example.studyplatform.mapper.CourseMapper;
import com.example.studyplatform.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер курсов */
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Tag(name = "Courses", description = "Educational courses")
public class CourseController {

  private final CourseService courseService;
  private final CourseMapper courseMapper;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create course")
  public CourseResponse create(@Valid @RequestBody CourseRequest request) {
    return courseMapper.toResponse(
        courseService.create(
            courseMapper.toEntity(request), request.categoryId(), request.teacherId()));
  }

  @GetMapping
  @Operation(summary = "List courses, optionally filtered by category or teacher")
  public List<CourseResponse> findAll(
      @RequestParam(required = false) Long categoryId,
      @RequestParam(required = false) Long teacherId) {
    return courseService.findAll(categoryId, teacherId).stream()
        .map(courseMapper::toResponse)
        .toList();
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get course by id")
  public CourseFullResponse findById(@PathVariable Long id) {
    return courseMapper.toFullResponse(courseService.findFullById(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update course")
  public CourseResponse update(@PathVariable Long id, @Valid @RequestBody CourseRequest request) {
    return courseMapper.toResponse(
        courseService.update(
            id, courseMapper.toEntity(request), request.categoryId(), request.teacherId()));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete course")
  public void delete(@PathVariable Long id) {
    courseService.delete(id);
  }
}
