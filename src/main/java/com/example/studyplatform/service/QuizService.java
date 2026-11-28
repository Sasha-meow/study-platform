package com.example.studyplatform.service;

import com.example.studyplatform.entity.Module;
import com.example.studyplatform.entity.Quiz;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.QuizRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис тестов */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class QuizService {

  private final QuizRepository quizRepository;
  private final ModuleService moduleService;

  @Transactional
  public Quiz create(Quiz quiz, Long moduleId) {
    Module module = moduleService.findById(moduleId);

    if (quizRepository.existsByModuleId(moduleId)) {
      throw new BusinessException("Module " + moduleId + " already has a quiz");
    }

    quiz.setModule(module);
    return quizRepository.save(quiz);
  }

  public Quiz findById(Long id) {
    Quiz quiz =
        quizRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Quiz with id " + id + " not found"));
    quiz.getModule().getTitle();
    return quiz;
  }

  public List<Quiz> findAll(Long moduleId) {
    List<Quiz> quizzes =
        (moduleId != null)
            ? quizRepository.findByModuleId(moduleId).map(List::of).orElse(List.of())
            : quizRepository.findAll();
    quizzes.forEach(q -> q.getModule().getTitle());
    return quizzes;
  }

  @Transactional
  public Quiz update(Long id, Quiz patch, Long moduleId) {
    Quiz existing = findById(id);

    if (moduleId != null && !existing.getModule().getId().equals(moduleId)) {
      Module module = moduleService.findById(moduleId);
      if (quizRepository.existsByModuleId(moduleId)) {
        throw new BusinessException("Module " + moduleId + " already has a quiz");
      }
      existing.setModule(module);
    }

    existing.setTitle(patch.getTitle());
    existing.setTimeLimit(patch.getTimeLimit());
    return quizRepository.save(existing);
  }

  @Transactional
  public void delete(Long id) {
    Quiz quiz =
        quizRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Quiz with id " + id + " not found"));
    quizRepository.delete(quiz);
  }

  @Transactional(readOnly = true)
  public Quiz findFullById(Long id) {
    Quiz quiz = findById(id);
    quiz.getQuestions().forEach(q -> q.getOptions().size());
    return quiz;
  }
}
