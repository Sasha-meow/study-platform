package com.example.studyplatform.service;

import com.example.studyplatform.constant.QuestionType;
import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.*;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.AnswerOptionRepository;
import com.example.studyplatform.repository.EnrollmentRepository;
import com.example.studyplatform.repository.QuestionRepository;
import com.example.studyplatform.repository.QuizSubmissionRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис результатов тестов */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class QuizSubmissionService {

  private final QuizSubmissionRepository quizSubmissionRepository;
  private final QuestionRepository questionRepository;
  private final AnswerOptionRepository answerOptionRepository;
  private final EnrollmentRepository enrollmentRepository;
  private final UserService userService;
  private final QuizService quizService;

  @Transactional
  public QuizSubmission takeQuiz(Long quizId, Long studentId, Map<Long, List<Long>> answers) {
    User student = userService.findById(studentId);
    if (student.getRole() != Role.STUDENT) {
      throw new BusinessException("User " + studentId + " is not a student");
    }

    Quiz quiz = quizService.findById(quizId);

    Long courseId = quiz.getModule().getCourse().getId();
    if (!enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
      throw new BusinessException(
          "Student " + studentId + " is not enrolled in the course of this quiz");
    }

    List<Question> questions = questionRepository.findByQuizId(quizId);

    int correctCount = 0;
    for (Question question : questions) {
      List<Long> selected = answers.getOrDefault(question.getId(), List.of());
      Set<Long> selectedSet = new HashSet<>(selected);

      Set<Long> correctSet = new HashSet<>();
      for (AnswerOption option :
          answerOptionRepository.findByQuestionIdAndIsCorrectTrue(question.getId())) {
        correctSet.add(option.getId());
      }

      if (isCorrect(question.getType(), selectedSet, correctSet)) {
        correctCount++;
      }
    }

    QuizSubmission submission = new QuizSubmission();
    submission.setQuiz(quiz);
    submission.setStudent(student);
    submission.setScore(correctCount);
    return quizSubmissionRepository.save(submission);
  }

  private boolean isCorrect(QuestionType type, Set<Long> selected, Set<Long> correct) {
    if (correct.isEmpty()) {
      return false;
    }
    if (type == QuestionType.SINGLE_CHOICE) {
      return selected.size() == 1 && correct.contains(selected.iterator().next());
    }

    return selected.equals(correct);
  }

  public List<QuizSubmission> findByQuizId(Long quizId) {
    List<QuizSubmission> submissions = quizSubmissionRepository.findByQuizId(quizId);
    submissions.forEach(
        s -> {
          s.getQuiz().getTitle();
          s.getStudent().getName();
        });
    return submissions;
  }

  public List<QuizSubmission> findByStudentId(Long studentId) {
    List<QuizSubmission> submissions = quizSubmissionRepository.findByStudentId(studentId);
    submissions.forEach(
        s -> {
          s.getQuiz().getTitle();
          s.getStudent().getName();
        });
    return submissions;
  }

  public QuizSubmission findById(Long id) {
    QuizSubmission submission =
        quizSubmissionRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("QuizSubmission with id " + id + " not found"));
    submission.getQuiz().getTitle();
    submission.getStudent().getName();
    return submission;
  }
}
