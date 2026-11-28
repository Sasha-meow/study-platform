package com.example.studyplatform.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.studyplatform.constant.EnrollmentStatus;
import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.*;
import com.example.studyplatform.entity.Module;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class SubmissionServiceTest {

  @Autowired private SubmissionService submissionService;
  @Autowired private UserRepository userRepository;
  @Autowired private CategoryRepository categoryRepository;
  @Autowired private CourseRepository courseRepository;
  @Autowired private ModuleRepository moduleRepository;
  @Autowired private LessonRepository lessonRepository;
  @Autowired private AssignmentRepository assignmentRepository;
  @Autowired private EnrollmentRepository enrollmentRepository;

  @Test
  void shouldSubmitAndGrade() {
    Context ctx = prepareContext("submit.ok@example.com");

    Submission submission =
        submissionService.submit(ctx.assignmentId, ctx.studentId, "My solution");
    assertThat(submission.getId()).isNotNull();

    Submission graded = submissionService.grade(submission.getId(), 90, "Good");
    assertThat(graded.getScore()).isEqualTo(90);
  }

  @Test
  void shouldThrow_whenSubmittingTwice() {
    Context ctx = prepareContext("submit.twice@example.com");

    submissionService.submit(ctx.assignmentId, ctx.studentId, "First");
    assertThatThrownBy(() -> submissionService.submit(ctx.assignmentId, ctx.studentId, "Second"))
        .isInstanceOf(BusinessException.class);
  }

  @Test
  void shouldThrow_whenScoreExceedsMax() {
    Context ctx = prepareContext("submit.overscore@example.com");

    Submission submission = submissionService.submit(ctx.assignmentId, ctx.studentId, "Solution");
    assertThatThrownBy(() -> submissionService.grade(submission.getId(), 200, "Bad"))
        .isInstanceOf(BusinessException.class);
  }

  private record Context(Long studentId, Long assignmentId) {}

  private Context prepareContext(String studentEmail) {
    User student = new User();
    student.setName("Student");
    student.setEmail(studentEmail);
    student.setRole(Role.STUDENT);
    userRepository.save(student);

    User teacher = new User();
    teacher.setName("Teacher");
    teacher.setEmail("t." + studentEmail);
    teacher.setRole(Role.TEACHER);
    userRepository.save(teacher);

    Category category = new Category();
    category.setName("Cat " + studentEmail);
    categoryRepository.save(category);

    Course course = new Course();
    course.setTitle("Course " + studentEmail);
    course.setCategory(category);
    course.setTeacher(teacher);
    courseRepository.save(course);

    Module module = new Module();
    module.setTitle("Module");
    module.setOrderIndex(1);
    module.setCourse(course);
    moduleRepository.save(module);

    Lesson lesson = new Lesson();
    lesson.setTitle("Lesson");
    lesson.setModule(module);
    lessonRepository.save(lesson);

    Assignment assignment = new Assignment();
    assignment.setTitle("HW");
    assignment.setMaxScore(100);
    assignment.setLesson(lesson);
    assignmentRepository.save(assignment);

    Enrollment enrollment = new Enrollment();
    enrollment.setStudent(student);
    enrollment.setCourse(course);
    enrollment.setStatus(EnrollmentStatus.ACTIVE);
    enrollmentRepository.save(enrollment);

    return new Context(student.getId(), assignment.getId());
  }
}
