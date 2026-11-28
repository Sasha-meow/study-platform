package com.example.studyplatform.lazy;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.Category;
import com.example.studyplatform.entity.Course;
import com.example.studyplatform.entity.Module;
import com.example.studyplatform.entity.User;
import com.example.studyplatform.repository.CategoryRepository;
import com.example.studyplatform.repository.CourseRepository;
import com.example.studyplatform.repository.ModuleRepository;
import com.example.studyplatform.repository.UserRepository;
import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/** Демонстрация проблемы LazyInitializationException */
@SpringBootTest
@ActiveProfiles("test")
class LazyLoadingProblemTest {

  @Autowired private UserRepository userRepository;
  @Autowired private CategoryRepository categoryRepository;
  @Autowired private CourseRepository courseRepository;
  @Autowired private ModuleRepository moduleRepository;

  @Test
  void shouldThrowLazyInitializationException_whenAccessingModulesOutsideTransaction() {
    User teacher = new User();
    teacher.setName("Teacher");
    teacher.setEmail("lazy.teacher@example.com");
    teacher.setRole(Role.TEACHER);
    userRepository.save(teacher);

    Category category = new Category();
    category.setName("Lazy Category");
    categoryRepository.save(category);

    Course course = new Course();
    course.setTitle("Lazy Course");
    course.setCategory(category);
    course.setTeacher(teacher);
    courseRepository.save(course);

    Module module = new Module();
    module.setTitle("Module 1");
    module.setOrderIndex(1);
    module.setCourse(course);
    moduleRepository.save(module);

    Long courseId = course.getId();

    Course loaded = courseRepository.findById(courseId).orElseThrow();

    assertThatThrownBy(() -> loaded.getModules().size())
        .isInstanceOf(LazyInitializationException.class);
  }
}
