package com.example.studyplatform.bootstrap;

import com.example.studyplatform.constant.EnrollmentStatus;
import com.example.studyplatform.constant.QuestionType;
import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.*;
import com.example.studyplatform.entity.Module;
import com.example.studyplatform.repository.*;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/** Инициализация тестовыми данными */
@Component
@org.springframework.context.annotation.Profile("dev")
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

  private final UserRepository userRepository;
  private final ProfileRepository profileRepository;
  private final CategoryRepository categoryRepository;
  private final TagRepository tagRepository;
  private final CourseRepository courseRepository;
  private final ModuleRepository moduleRepository;
  private final LessonRepository lessonRepository;
  private final AssignmentRepository assignmentRepository;
  private final SubmissionRepository submissionRepository;
  private final EnrollmentRepository enrollmentRepository;
  private final QuizRepository quizRepository;
  private final QuestionRepository questionRepository;
  private final AnswerOptionRepository answerOptionRepository;
  private final QuizSubmissionRepository quizSubmissionRepository;
  private final CourseReviewRepository courseReviewRepository;

  @Override
  public void run(String... args) {
    if (userRepository.count() > 0) {
      return;
    }

    User admin = createUser("Admin", "admin@test.com", Role.ADMIN, "Platform administrator");
    User teacher1 = createUser("Java Teacher", "java@test.com", Role.TEACHER, "Java instructor");
    User teacher2 =
        createUser("Database teacher", "database@test.com", Role.TEACHER, "Database instructor");
    User student1 = createUser("Student Ivan", "ivan@test.com", Role.STUDENT, "First year student");
    User student2 =
        createUser("Student Meow", "meow@test.com", Role.STUDENT, "Second year student");

    Category programming = createCategory("Programming");
    Category databases = createCategory("Databases");

    Tag java = createTag("Java");
    Tag hibernate = createTag("Hibernate");
    Tag sql = createTag("SQL");

    Course javaCourse = new Course();
    javaCourse.setTitle("Java Basics");
    javaCourse.setDescription("Introduction to Java and Hibernate");
    javaCourse.setDuration("40h");
    javaCourse.setCategory(programming);
    javaCourse.setTeacher(teacher1);
    javaCourse.getTags().add(java);
    javaCourse.getTags().add(hibernate);
    javaCourse = courseRepository.save(javaCourse);

    Module javaModule1 = createModule(javaCourse, "Introduction", 1);
    Module javaModule2 = createModule(javaCourse, "ORM with Hibernate", 2);

    Lesson javaLesson1 =
        createLesson(javaModule1, "What is Java?", "Java overview", "https://example.com/v1");
    Lesson javaLesson2 =
        createLesson(
            javaModule2, "Hibernate Basics", "Entities and mappings", "https://example.com/v2");

    Assignment hw1 =
        createAssignment(javaLesson2, "Hibernate Homework", "Create entity mappings", 100);

    Course sqlCourse = new Course();
    sqlCourse.setTitle("SQL Basics");
    sqlCourse.setDescription("Introduction to SQL and PostgreSQL");
    sqlCourse.setDuration("20h");
    sqlCourse.setCategory(databases);
    sqlCourse.setTeacher(teacher2);
    sqlCourse.getTags().add(sql);
    sqlCourse = courseRepository.save(sqlCourse);

    Module sqlModule = createModule(sqlCourse, "Queries", 1);
    Lesson sqlLesson = createLesson(sqlModule, "SELECT basics", "SELECT, WHERE, ORDER BY", null);

    createEnrollment(student1, javaCourse);
    createEnrollment(student1, sqlCourse);
    createEnrollment(student2, javaCourse);

    Submission submission = new Submission();
    submission.setAssignment(hw1);
    submission.setStudent(student1);
    submission.setContent("My Hibernate mapping solution");
    submission.setScore(85);
    submission.setFeedback("Good work");
    submissionRepository.save(submission);

    Quiz quiz = new Quiz();
    quiz.setTitle("Hibernate Quiz");
    quiz.setTimeLimit(30);
    quiz.setModule(javaModule2);
    quiz = quizRepository.save(quiz);

    Question q1 = createQuestion(quiz, "What is an Entity?", QuestionType.SINGLE_CHOICE);
    AnswerOption q1Correct = createOption(q1, "A JPA-mapped class", true);
    createOption(q1, "A database table", false);
    createOption(q1, "A Java interface", false);

    Question q2 = createQuestion(quiz, "Which are JPA annotations?", QuestionType.MULTIPLE_CHOICE);
    AnswerOption q2a = createOption(q2, "@Entity", true);
    AnswerOption q2b = createOption(q2, "@Table", true);
    createOption(q2, "@Controller", false);

    QuizSubmission quizSubmission = new QuizSubmission();
    quizSubmission.setQuiz(quiz);
    quizSubmission.setStudent(student1);
    quizSubmission.setScore(2);
    quizSubmissionRepository.save(quizSubmission);

    CourseReview review = new CourseReview();
    review.setCourse(javaCourse);
    review.setStudent(student1);
    review.setRating(5);
    review.setComment("Great course!");
    courseReviewRepository.save(review);
  }

  private User createUser(String name, String email, Role role, String bio) {
    User user = new User();
    user.setName(name);
    user.setEmail(email);
    user.setRole(role);
    user = userRepository.save(user);

    Profile profile = new Profile();
    profile.setBio(bio);
    profile.setUser(user);
    profileRepository.save(profile);

    return user;
  }

  private Category createCategory(String name) {
    Category category = new Category();
    category.setName(name);
    return categoryRepository.save(category);
  }

  private Tag createTag(String name) {
    Tag tag = new Tag();
    tag.setName(name);
    return tagRepository.save(tag);
  }

  private Module createModule(Course course, String title, int orderIndex) {
    Module module = new Module();
    module.setTitle(title);
    module.setOrderIndex(orderIndex);
    module.setCourse(course);
    return moduleRepository.save(module);
  }

  private Lesson createLesson(Module module, String title, String content, String videoUrl) {
    Lesson lesson = new Lesson();
    lesson.setTitle(title);
    lesson.setContent(content);
    lesson.setVideoUrl(videoUrl);
    lesson.setModule(module);
    return lessonRepository.save(lesson);
  }

  private Assignment createAssignment(
      Lesson lesson, String title, String description, int maxScore) {
    Assignment assignment = new Assignment();
    assignment.setTitle(title);
    assignment.setDescription(description);
    assignment.setMaxScore(maxScore);
    assignment.setDueDate(LocalDateTime.now().plusDays(7));
    assignment.setLesson(lesson);
    return assignmentRepository.save(assignment);
  }

  private void createEnrollment(User student, Course course) {
    Enrollment enrollment = new Enrollment();
    enrollment.setStudent(student);
    enrollment.setCourse(course);
    enrollment.setStatus(EnrollmentStatus.ACTIVE);
    enrollmentRepository.save(enrollment);
  }

  private Question createQuestion(Quiz quiz, String text, QuestionType type) {
    Question question = new Question();
    question.setText(text);
    question.setType(type);
    question.setQuiz(quiz);
    return questionRepository.save(question);
  }

  private AnswerOption createOption(Question question, String text, boolean isCorrect) {
    AnswerOption option = new AnswerOption();
    option.setText(text);
    option.setCorrect(isCorrect);
    option.setQuestion(question);
    return answerOptionRepository.save(option);
  }
}
