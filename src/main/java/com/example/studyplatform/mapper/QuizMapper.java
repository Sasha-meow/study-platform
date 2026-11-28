package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.AnswerOptionResponse;
import com.example.studyplatform.dto.QuestionWithOptionsResponse;
import com.example.studyplatform.dto.QuizFullResponse;
import com.example.studyplatform.dto.QuizRequest;
import com.example.studyplatform.dto.QuizResponse;
import com.example.studyplatform.entity.Question;
import com.example.studyplatform.entity.Quiz;
import java.util.List;
import org.springframework.stereotype.Component;

/** Маппер теста */
@Component
public class QuizMapper {

  public Quiz toEntity(QuizRequest request) {
    Quiz entity = new Quiz();
    entity.setTitle(request.title());
    entity.setTimeLimit(request.timeLimit());
    return entity;
  }

  public QuizResponse toResponse(Quiz entity) {
    return new QuizResponse(
        entity.getId(),
        entity.getTitle(),
        entity.getTimeLimit(),
        entity.getModule().getId(),
        entity.getModule().getTitle(),
        entity.getCreatedAt());
  }

  public QuizFullResponse toFullResponse(Quiz entity) {
    List<QuestionWithOptionsResponse> questions =
        entity.getQuestions().stream().map(this::toQuestionWithOptions).toList();

    return new QuizFullResponse(
        entity.getId(),
        entity.getTitle(),
        entity.getTimeLimit(),
        entity.getModule().getId(),
        entity.getModule().getTitle(),
        questions,
        entity.getCreatedAt());
  }

  private QuestionWithOptionsResponse toQuestionWithOptions(Question question) {
    List<AnswerOptionResponse> options =
        question.getOptions().stream()
            .map(
                o ->
                    new AnswerOptionResponse(
                        o.getId(), o.getText(), o.isCorrect(), o.getQuestion().getId()))
            .toList();

    return new QuestionWithOptionsResponse(
        question.getId(), question.getText(), question.getType(), options);
  }
}
