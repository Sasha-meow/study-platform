package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.AnswerOptionRequest;
import com.example.studyplatform.dto.AnswerOptionResponse;
import com.example.studyplatform.entity.AnswerOption;
import org.springframework.stereotype.Component;

/** Маппер варианта ответа */
@Component
public class AnswerOptionMapper {

  public AnswerOption toEntity(AnswerOptionRequest request) {
    AnswerOption entity = new AnswerOption();
    entity.setText(request.text());
    entity.setCorrect(request.isCorrect());
    return entity;
  }

  public AnswerOptionResponse toResponse(AnswerOption entity) {
    return new AnswerOptionResponse(
        entity.getId(), entity.getText(), entity.isCorrect(), entity.getQuestion().getId());
  }
}
