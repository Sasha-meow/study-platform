package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Module;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория модулей курса */
public interface ModuleRepository extends JpaRepository<Module, Long> {

  List<Module> findByCourseIdOrderByOrderIndexAsc(Long courseId);

  boolean existsByCourseIdAndTitle(Long courseId, String title);
}
