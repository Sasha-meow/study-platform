package com.example.studyplatform.service;

import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.Assignment;
import com.example.studyplatform.entity.Submission;
import com.example.studyplatform.entity.User;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.EnrollmentRepository;
import com.example.studyplatform.repository.SubmissionRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис решений заданий */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubmissionService {

  private final SubmissionRepository submissionRepository;
  private final EnrollmentRepository enrollmentRepository;
  private final UserService userService;
  private final AssignmentService assignmentService;

  @Transactional
  public Submission submit(Long assignmentId, Long studentId, String content) {
    User student = userService.findById(studentId);
    if (student.getRole() != Role.STUDENT) {
      throw new BusinessException("User " + studentId + " is not a student");
    }

    Assignment assignment = assignmentService.findById(assignmentId);

    Long courseId = assignment.getLesson().getModule().getCourse().getId();
    if (!enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
      throw new BusinessException(
          "Student " + studentId + " is not enrolled in the course of this assignment");
    }

    if (submissionRepository.existsByAssignmentIdAndStudentId(assignmentId, studentId)) {
      throw new BusinessException("Student " + studentId + " already submitted this assignment");
    }

    Submission submission = new Submission();
    submission.setAssignment(assignment);
    submission.setStudent(student);
    submission.setContent(content);
    return submissionRepository.save(submission);
  }

  public Submission findById(Long id) {
    Submission submission =
        submissionRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Submission with id " + id + " not found"));
    submission.getAssignment().getTitle();
    submission.getStudent().getName();
    return submission;
  }

  public List<Submission> findByAssignmentId(Long assignmentId) {
    List<Submission> submissions = submissionRepository.findByAssignmentId(assignmentId);
    submissions.forEach(
        s -> {
          s.getAssignment().getTitle();
          s.getStudent().getName();
        });
    return submissions;
  }

  public List<Submission> findByStudentId(Long studentId) {
    List<Submission> submissions = submissionRepository.findByStudentId(studentId);
    submissions.forEach(
        s -> {
          s.getAssignment().getTitle();
          s.getStudent().getName();
        });
    return submissions;
  }

  @Transactional
  public Submission grade(Long submissionId, Integer score, String feedback) {
    Submission submission = findById(submissionId);

    if (score < 0) {
      throw new BusinessException("Score must be non-negative");
    }
    if (score > submission.getAssignment().getMaxScore()) {
      throw new BusinessException(
          "Score " + score + " exceeds max score " + submission.getAssignment().getMaxScore());
    }

    submission.setScore(score);
    submission.setFeedback(feedback);
    return submissionRepository.save(submission);
  }
}
