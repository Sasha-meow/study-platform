package com.example.studyplatform.service;

import com.example.studyplatform.entity.Lesson;
import com.example.studyplatform.entity.Module;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.LessonRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис уроков */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LessonService {

  private final LessonRepository lessonRepository;
  private final ModuleService moduleService;

  @Transactional
  public Lesson create(Lesson lesson, Long moduleId) {
    Module module = moduleService.findById(moduleId);
    lesson.setModule(module);
    return lessonRepository.save(lesson);
  }

  public Lesson findById(Long id) {
    Lesson lesson =
        lessonRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Lesson with id " + id + " not found"));
    lesson.getModule().getId();
    return lesson;
  }

  public List<Lesson> findByModuleId(Long moduleId) {
    List<Lesson> lessons = lessonRepository.findByModuleId(moduleId);
    lessons.forEach(l -> l.getModule().getId());
    return lessons;
  }

  public List<Lesson> findAll() {
    List<Lesson> lessons = lessonRepository.findAll();
    lessons.forEach(l -> l.getModule().getId());
    return lessons;
  }

  @Transactional
  public Lesson update(Long id, Lesson patch, Long moduleId) {
    Lesson existing = findById(id);

    if (moduleId != null) {
      Module module = moduleService.findById(moduleId);
      existing.setModule(module);
    }

    existing.setTitle(patch.getTitle());
    existing.setContent(patch.getContent());
    existing.setVideoUrl(patch.getVideoUrl());
    return lessonRepository.save(existing);
  }

  @Transactional
  public void delete(Long id) {
    Lesson lesson = findById(id);

    if (!lesson.getAssignments().isEmpty()) {
      throw new BusinessException("Cannot delete lesson: lesson has assignments");
    }

    lessonRepository.delete(lesson);
  }
}
