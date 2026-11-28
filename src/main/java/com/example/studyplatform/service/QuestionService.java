package com.example.studyplatform.service;

import com.example.studyplatform.entity.Question;
import com.example.studyplatform.entity.Quiz;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.QuestionRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис вопросов теста */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class QuestionService {

  private final QuestionRepository questionRepository;
  private final QuizService quizService;

  @Transactional
  public Question create(Question question, Long quizId) {
    Quiz quiz = quizService.findById(quizId);
    question.setQuiz(quiz);
    return questionRepository.save(question);
  }

  public Question findById(Long id) {
    Question question =
        questionRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Question with id " + id + " not found"));
    question.getQuiz().getId();
    return question;
  }

  public List<Question> findByQuizId(Long quizId) {
    List<Question> questions = questionRepository.findByQuizId(quizId);
    questions.forEach(q -> q.getQuiz().getId());
    return questions;
  }

  @Transactional
  public Question update(Long id, Question patch) {
    Question existing = findById(id);
    existing.setText(patch.getText());
    existing.setType(patch.getType());
    return questionRepository.save(existing);
  }

  @Transactional
  public void delete(Long id) {
    Question question = findById(id);
    questionRepository.delete(question);
  }
}
