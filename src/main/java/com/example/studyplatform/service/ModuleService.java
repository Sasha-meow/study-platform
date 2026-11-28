package com.example.studyplatform.service;

import com.example.studyplatform.entity.Course;
import com.example.studyplatform.entity.Module;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.ModuleRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис модулей курса */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ModuleService {

  private final ModuleRepository moduleRepository;
  private final CourseService courseService;

  @Transactional
  public Module create(Module module, Long courseId) {
    Course course = courseService.findById(courseId);

    if (moduleRepository.existsByCourseIdAndTitle(courseId, module.getTitle())) {
      throw new BusinessException(
          "Module with title '" + module.getTitle() + "' already exists in this course");
    }

    module.setCourse(course);
    return moduleRepository.save(module);
  }

  public Module findById(Long id) {
    Module module =
        moduleRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Module with id " + id + " not found"));
    module.getCourse().getId();
    return module;
  }

  public List<Module> findByCourseId(Long courseId) {
    List<Module> modules = moduleRepository.findByCourseIdOrderByOrderIndexAsc(courseId);
    modules.forEach(m -> m.getCourse().getId());
    return modules;
  }

  public List<Module> findAll() {
    List<Module> modules = moduleRepository.findAll();
    modules.forEach(m -> m.getCourse().getId());
    return modules;
  }

  @Transactional
  public Module update(Long id, Module patch, Long courseId) {
    Module existing = findById(id);

    if (courseId != null) {
      Course course = courseService.findById(courseId);
      existing.setCourse(course);
    }

    existing.setTitle(patch.getTitle());
    existing.setOrderIndex(patch.getOrderIndex());
    existing.setDescription(patch.getDescription());
    return moduleRepository.save(existing);
  }

  @Transactional
  public void delete(Long id) {
    Module module = findById(id);

    if (module.getQuiz() != null) {
      throw new BusinessException("Cannot delete module: module has a quiz");
    }
    if (!module.getLessons().isEmpty()) {
      throw new BusinessException("Cannot delete module: module has lessons");
    }

    moduleRepository.delete(module);
  }
}
