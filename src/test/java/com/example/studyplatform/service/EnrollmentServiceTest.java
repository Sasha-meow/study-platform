package com.example.studyplatform.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.Category;
import com.example.studyplatform.entity.Course;
import com.example.studyplatform.entity.Enrollment;
import com.example.studyplatform.entity.User;
import com.example.studyplatform.exception.BusinessException;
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
class EnrollmentServiceTest {

  @Autowired private EnrollmentService enrollmentService;
  @Autowired private UserRepository userRepository;
  @Autowired private CategoryRepository categoryRepository;
  @Autowired private CourseRepository courseRepository;

  @Test
  void shouldEnrollStudent() {
    User student = createStudent("enroll.student@example.com");
    Course course = createCourse("Enroll Course");

    Enrollment enrollment = enrollmentService.enroll(student.getId(), course.getId());

    assertThat(enrollment.getId()).isNotNull();
    assertThat(enrollment.getStatus().name()).isEqualTo("ACTIVE");
  }

  @Test
  void shouldThrow_whenEnrollingTwice() {
    User student = createStudent("enroll.twice@example.com");
    Course course = createCourse("Enroll Twice Course");

    enrollmentService.enroll(student.getId(), course.getId());

    assertThatThrownBy(() -> enrollmentService.enroll(student.getId(), course.getId()))
        .isInstanceOf(BusinessException.class);
  }

  private User createStudent(String email) {
    User student = new User();
    student.setName("Student");
    student.setEmail(email);
    student.setRole(Role.STUDENT);
    return userRepository.save(student);
  }

  private Course createCourse(String title) {
    User teacher = new User();
    teacher.setName("Teacher");
    teacher.setEmail(title.replace(" ", "") + ".teacher@example.com");
    teacher.setRole(Role.TEACHER);
    userRepository.save(teacher);

    Category category = new Category();
    category.setName(title + " Category");
    categoryRepository.save(category);

    Course course = new Course();
    course.setTitle(title);
    course.setCategory(category);
    course.setTeacher(teacher);
    return courseRepository.save(course);
  }
}
