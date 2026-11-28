package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Assignment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория заданий */
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

  List<Assignment> findByLessonId(Long lessonId);
}
