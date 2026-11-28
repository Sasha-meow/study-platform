package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Course;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория курсов */
public interface CourseRepository extends JpaRepository<Course, Long> {

  List<Course> findByTeacherId(Long teacherId);

  List<Course> findByCategoryId(Long categoryId);

  List<Course> findByTitleContainingIgnoreCase(String titlePart);
}
