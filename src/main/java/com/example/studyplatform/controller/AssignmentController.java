package com.example.studyplatform.controller;

import com.example.studyplatform.dto.*;
import com.example.studyplatform.mapper.AssignmentMapper;
import com.example.studyplatform.mapper.SubmissionMapper;
import com.example.studyplatform.service.AssignmentService;
import com.example.studyplatform.service.SubmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер заданий и решений */
@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
@Tag(name = "Assignments", description = "Assignments and submissions")
public class AssignmentController {

  private final AssignmentService assignmentService;
  private final SubmissionService submissionService;
  private final AssignmentMapper assignmentMapper;
  private final SubmissionMapper submissionMapper;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create assignment in lesson")
  public AssignmentResponse create(@Valid @RequestBody AssignmentRequest request) {
    return assignmentMapper.toResponse(
        assignmentService.create(assignmentMapper.toEntity(request), request.lessonId()));
  }

  @GetMapping
  @Operation(summary = "List assignments, optionally filtered by lessonId")
  public List<AssignmentResponse> findAll(@RequestParam(required = false) Long lessonId) {
    return assignmentService.findAll(lessonId).stream().map(assignmentMapper::toResponse).toList();
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get assignment by id")
  public AssignmentResponse findById(@PathVariable Long id) {
    return assignmentMapper.toResponse(assignmentService.findById(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update assignment")
  public AssignmentResponse update(
      @PathVariable Long id, @Valid @RequestBody AssignmentRequest request) {
    return assignmentMapper.toResponse(
        assignmentService.update(id, assignmentMapper.toEntity(request), request.lessonId()));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete assignment")
  public void delete(@PathVariable Long id) {
    assignmentService.delete(id);
  }

  @PostMapping("/{id}/submit")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Submit assignment solution")
  public SubmissionResponse submit(
      @PathVariable Long id, @Valid @RequestBody SubmissionRequest request) {
    return submissionMapper.toResponse(
        submissionService.submit(id, request.studentId(), request.content()));
  }

  @GetMapping("/{id}/submissions")
  @Operation(summary = "List submissions for assignment")
  public List<SubmissionResponse> listSubmissions(@PathVariable Long id) {
    return submissionService.findByAssignmentId(id).stream()
        .map(submissionMapper::toResponse)
        .toList();
  }
}
