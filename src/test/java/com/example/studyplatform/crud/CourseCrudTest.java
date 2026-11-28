package com.example.studyplatform.crud;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.Category;
import com.example.studyplatform.entity.Course;
import com.example.studyplatform.entity.User;
import com.example.studyplatform.repository.CategoryRepository;
import com.example.studyplatform.repository.CourseRepository;
import com.example.studyplatform.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CourseCrudTest {

  @Autowired private UserRepository userRepository;
  @Autowired private CategoryRepository categoryRepository;
  @Autowired private CourseRepository courseRepository;

  @Test
  void shouldCreateCourseWithCategoryAndTeacher() {
    User teacher = new User();
    teacher.setName("Teacher");
    teacher.setEmail("crud.teacher@example.com");
    teacher.setRole(Role.TEACHER);
    userRepository.save(teacher);

    Category category = new Category();
    category.setName("Programming");
    categoryRepository.save(category);

    Course course = new Course();
    course.setTitle("Java Basics");
    course.setCategory(category);
    course.setTeacher(teacher);
    Course saved = courseRepository.save(course);

    assertThat(saved.getId()).isNotNull();
    assertThat(saved.getCategory().getName()).isEqualTo("Programming");
    assertThat(saved.getTeacher().getName()).isEqualTo("Teacher");
  }
}
