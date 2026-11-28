package com.example.studyplatform.controller;

import com.example.studyplatform.dto.GradeRequest;
import com.example.studyplatform.dto.SubmissionResponse;
import com.example.studyplatform.mapper.SubmissionMapper;
import com.example.studyplatform.service.SubmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер решений заданий */
@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
@Tag(name = "Submissions", description = "Assignment submissions and grading")
public class SubmissionController {

  private final SubmissionService submissionService;
  private final SubmissionMapper submissionMapper;

  @GetMapping("/{id}")
  @Operation(summary = "Get submission by id")
  public SubmissionResponse findById(@PathVariable Long id) {
    return submissionMapper.toResponse(submissionService.findById(id));
  }

  @PutMapping("/{id}/grade")
  @Operation(summary = "Grade submission")
  public SubmissionResponse grade(@PathVariable Long id, @Valid @RequestBody GradeRequest request) {
    return submissionMapper.toResponse(
        submissionService.grade(id, request.score(), request.feedback()));
  }

  @GetMapping
  @Operation(summary = "List submissions, optionally filtered by studentId")
  public List<SubmissionResponse> findAll(@RequestParam(required = false) Long studentId) {
    if (studentId != null) {
      return submissionService.findByStudentId(studentId).stream()
          .map(submissionMapper::toResponse)
          .toList();
    }
    return List.of();
  }
}
