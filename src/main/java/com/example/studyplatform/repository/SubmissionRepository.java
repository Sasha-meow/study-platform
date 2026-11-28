package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Submission;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория решений заданий */
public interface SubmissionRepository extends JpaRepository<Submission, Long> {

  List<Submission> findByAssignmentId(Long assignmentId);

  List<Submission> findByStudentId(Long studentId);

  Optional<Submission> findByAssignmentIdAndStudentId(Long assignmentId, Long studentId);

  boolean existsByAssignmentIdAndStudentId(Long assignmentId, Long studentId);
}
