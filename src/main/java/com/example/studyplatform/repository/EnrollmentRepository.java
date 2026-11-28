package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Enrollment;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория записей на курс */
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

  List<Enrollment> findByCourseId(Long courseId);

  List<Enrollment> findByStudentId(Long studentId);

  Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);

  boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}
