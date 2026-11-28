package com.example.studyplatform.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.studyplatform.constant.EnrollmentStatus;
import com.example.studyplatform.constant.QuestionType;
import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.*;
import com.example.studyplatform.entity.Module;
import com.example.studyplatform.repository.*;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class QuizSubmissionServiceTest {

  @Autowired private QuizSubmissionService quizSubmissionService;
  @Autowired private UserRepository userRepository;
  @Autowired private CategoryRepository categoryRepository;
  @Autowired private CourseRepository courseRepository;
  @Autowired private ModuleRepository moduleRepository;
  @Autowired private QuizRepository quizRepository;
  @Autowired private QuestionRepository questionRepository;
  @Autowired private AnswerOptionRepository answerOptionRepository;
  @Autowired private EnrollmentRepository enrollmentRepository;

  @Test
  void shouldCalculateScoreForSingleChoice() {
    Context ctx = prepareQuiz();

    QuizSubmission submission =
        quizSubmissionService.takeQuiz(
            ctx.quizId, ctx.studentId, Map.of(ctx.questionId, List.of(ctx.correctOptionId)));

    assertThat(submission.getScore()).isEqualTo(1);
  }

  @Test
  void shouldReturnZero_whenAnswerWrong() {
    Context ctx = prepareQuiz();

    QuizSubmission submission =
        quizSubmissionService.takeQuiz(
            ctx.quizId, ctx.studentId, Map.of(ctx.questionId, List.of(ctx.wrongOptionId)));

    assertThat(submission.getScore()).isEqualTo(0);
  }

  private record Context(
      Long studentId, Long quizId, Long questionId, Long correctOptionId, Long wrongOptionId) {}

  private Context prepareQuiz() {
    String suffix = System.nanoTime() + "";

    User student = new User();
    student.setName("Student");
    student.setEmail("quiz." + suffix + "@example.com");
    student.setRole(Role.STUDENT);
    userRepository.save(student);

    User teacher = new User();
    teacher.setName("Teacher");
    teacher.setEmail("quiz.t." + suffix + "@example.com");
    teacher.setRole(Role.TEACHER);
    userRepository.save(teacher);

    Category category = new Category();
    category.setName("Cat " + suffix);
    categoryRepository.save(category);

    Course course = new Course();
    course.setTitle("Course " + suffix);
    course.setCategory(category);
    course.setTeacher(teacher);
    courseRepository.save(course);

    Module module = new Module();
    module.setTitle("Module");
    module.setOrderIndex(1);
    module.setCourse(course);
    moduleRepository.save(module);

    Quiz quiz = new Quiz();
    quiz.setTitle("Quiz");
    quiz.setModule(module);
    quizRepository.save(quiz);

    Question question = new Question();
    question.setText("2+2?");
    question.setType(QuestionType.SINGLE_CHOICE);
    question.setQuiz(quiz);
    questionRepository.save(question);

    AnswerOption correct = new AnswerOption();
    correct.setText("4");
    correct.setCorrect(true);
    correct.setQuestion(question);
    answerOptionRepository.save(correct);

    AnswerOption wrong = new AnswerOption();
    wrong.setText("5");
    wrong.setCorrect(false);
    wrong.setQuestion(question);
    answerOptionRepository.save(wrong);

    Enrollment enrollment = new Enrollment();
    enrollment.setStudent(student);
    enrollment.setCourse(course);
    enrollment.setStatus(EnrollmentStatus.ACTIVE);
    enrollmentRepository.save(enrollment);

    return new Context(
        student.getId(), quiz.getId(), question.getId(), correct.getId(), wrong.getId());
  }
}
