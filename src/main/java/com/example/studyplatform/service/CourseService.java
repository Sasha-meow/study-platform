package com.example.studyplatform.service;

import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.Category;
import com.example.studyplatform.entity.Course;
import com.example.studyplatform.entity.User;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.CourseRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис курсов */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseService {
  private final CourseRepository courseRepository;
  private final CategoryService categoryService;
  private final UserService userService;

  @Transactional
  public Course create(Course course, Long categoryId, Long teacherId) {
    Category category = categoryService.findById(categoryId);
    User teacher = userService.findById(teacherId);

    if (teacher.getRole() != Role.TEACHER) {
      throw new BusinessException("User " + teacherId + " is not a teacher");
    }

    course.setCategory(category);
    course.setTeacher(teacher);
    return courseRepository.save(course);
  }

  public Course findById(Long id) {
    Course course =
        courseRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Course with id " + id + " not found"));

    course.getCategory().getName();
    course.getTeacher().getName();
    return course;
  }

  public Course findFullById(Long id) {
    Course course =
        courseRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Course with id " + id + " not found"));

    course.getCategory().getName();
    course.getTeacher().getName();
    course.getModules().forEach(m -> m.getLessons().size());
    return course;
  }

  public List<Course> findAll(Long categoryId, Long teacherId) {
    List<Course> courses;
    if (categoryId != null && teacherId != null) {
      courses =
          courseRepository.findAll().stream()
              .filter(c -> c.getCategory().getId().equals(categoryId))
              .filter(c -> c.getTeacher().getId().equals(teacherId))
              .toList();
    } else if (categoryId != null) {
      courses = courseRepository.findByCategoryId(categoryId);
    } else if (teacherId != null) {
      courses = courseRepository.findByTeacherId(teacherId);
    } else {
      courses = courseRepository.findAll();
    }
    courses.forEach(
        c -> {
          c.getCategory().getName();
          c.getTeacher().getName();
        });
    return courses;
  }

  @Transactional
  public Course update(Long id, Course patch, Long categoryId, Long teacherId) {
    Course existing = findById(id);

    if (categoryId != null) {
      Category category = categoryService.findById(categoryId);
      existing.setCategory(category);
    }

    if (teacherId != null) {
      User teacher = userService.findById(teacherId);
      if (teacher.getRole() != Role.TEACHER) {
        throw new BusinessException("User " + teacherId + " is not a teacher");
      }
      existing.setTeacher(teacher);
    }

    existing.setTitle(patch.getTitle());
    existing.setDescription(patch.getDescription());
    existing.setDuration(patch.getDuration());
    return courseRepository.save(existing);
  }

  @Transactional
  public void delete(Long id) {
    Course course = findById(id);
    if (!course.getEnrollments().isEmpty()) {
      throw new BusinessException("Cannot delete course: course has enrollments");
    }
    if (!course.getReviews().isEmpty()) {
      throw new BusinessException("Cannot delete course: course has reviews");
    }
    courseRepository.delete(course);
  }
}
