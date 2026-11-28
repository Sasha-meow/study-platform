package com.example.studyplatform.controller;

import com.example.studyplatform.dto.EnrollmentRequest;
import com.example.studyplatform.dto.EnrollmentResponse;
import com.example.studyplatform.dto.EnrollmentStatusRequest;
import com.example.studyplatform.mapper.EnrollmentMapper;
import com.example.studyplatform.service.EnrollmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер записей на курс */
@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
@Tag(name = "Enrollments", description = "Students enrollment into courses")
public class EnrollmentController {

  private final EnrollmentService enrollmentService;
  private final EnrollmentMapper enrollmentMapper;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Enroll student into course")
  public EnrollmentResponse enroll(@Valid @RequestBody EnrollmentRequest request) {
    return enrollmentMapper.toResponse(
        enrollmentService.enroll(request.studentId(), request.courseId()));
  }

  @GetMapping
  @Operation(summary = "List enrollments, optionally filtered by courseId or studentId")
  public List<EnrollmentResponse> findAll(
      @RequestParam(required = false) Long courseId,
      @RequestParam(required = false) Long studentId) {
    return enrollmentService.findAll(courseId, studentId).stream()
        .map(enrollmentMapper::toResponse)
        .toList();
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get enrollment by id")
  public EnrollmentResponse findById(@PathVariable Long id) {
    return enrollmentMapper.toResponse(enrollmentService.findById(id));
  }

  @PutMapping("/{id}/status")
  @Operation(summary = "Update enrollment status")
  public EnrollmentResponse updateStatus(
      @PathVariable Long id, @Valid @RequestBody EnrollmentStatusRequest request) {
    return enrollmentMapper.toResponse(enrollmentService.updateStatus(id, request.status()));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete enrollment (unenroll)")
  public void delete(@PathVariable Long id) {
    enrollmentService.delete(id);
  }
}
