package com.example.studyplatform.service;

import com.example.studyplatform.entity.AnswerOption;
import com.example.studyplatform.entity.Question;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.AnswerOptionRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис вариантов ответа */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AnswerOptionService {

  private final AnswerOptionRepository answerOptionRepository;
  private final QuestionService questionService;

  @Transactional
  public AnswerOption create(AnswerOption option, Long questionId) {
    Question question = questionService.findById(questionId);
    option.setQuestion(question);
    return answerOptionRepository.save(option);
  }

  public AnswerOption findById(Long id) {
    return answerOptionRepository
        .findById(id)
        .orElseThrow(
            () -> new ResourceNotFoundException("AnswerOption with id " + id + " not found"));
  }

  public List<AnswerOption> findByQuestionId(Long questionId) {
    return answerOptionRepository.findByQuestionId(questionId);
  }

  @Transactional
  public AnswerOption update(Long id, AnswerOption patch) {
    AnswerOption existing = findById(id);
    existing.setText(patch.getText());
    existing.setCorrect(patch.isCorrect());
    return answerOptionRepository.save(existing);
  }

  @Transactional
  public void delete(Long id) {
    AnswerOption option = findById(id);
    answerOptionRepository.delete(option);
  }
}
