package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Lesson;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория уроков */
public interface LessonRepository extends JpaRepository<Lesson, Long> {

  List<Lesson> findByModuleId(Long moduleId);
}
