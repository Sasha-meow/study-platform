package com.example.studyplatform.controller;

import com.example.studyplatform.dto.CourseReviewRequest;
import com.example.studyplatform.dto.CourseReviewResponse;
import com.example.studyplatform.mapper.CourseReviewMapper;
import com.example.studyplatform.service.CourseReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер отзывов о курсе */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Course Reviews", description = "Student reviews for courses")
public class CourseReviewController {

  private final CourseReviewService courseReviewService;
  private final CourseReviewMapper courseReviewMapper;

  @PostMapping("/courses/{courseId}/reviews")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create review for course")
  public CourseReviewResponse create(
      @PathVariable Long courseId, @Valid @RequestBody CourseReviewRequest request) {
    return courseReviewMapper.toResponse(
        courseReviewService.create(courseId, courseReviewMapper.toEntity(request)));
  }

  @GetMapping("/courses/{courseId}/reviews")
  @Operation(summary = "List reviews for course")
  public List<CourseReviewResponse> findByCourse(@PathVariable Long courseId) {
    return courseReviewService.findByCourseId(courseId).stream()
        .map(courseReviewMapper::toResponse)
        .toList();
  }

  @GetMapping("/reviews")
  @Operation(summary = "List reviews by student")
  public List<CourseReviewResponse> findByStudent(@RequestParam Long studentId) {
    return courseReviewService.findByStudentId(studentId).stream()
        .map(courseReviewMapper::toResponse)
        .toList();
  }

  @DeleteMapping("/reviews/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete review")
  public void delete(@PathVariable Long id) {
    courseReviewService.delete(id);
  }
}
