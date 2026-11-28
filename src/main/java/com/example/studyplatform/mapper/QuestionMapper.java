package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.QuestionRequest;
import com.example.studyplatform.dto.QuestionResponse;
import com.example.studyplatform.entity.Question;
import org.springframework.stereotype.Component;

/** Маппер вопроса */
@Component
public class QuestionMapper {

  public Question toEntity(QuestionRequest request) {
    Question entity = new Question();
    entity.setText(request.text());
    entity.setType(request.type());
    return entity;
  }

  public QuestionResponse toResponse(Question entity) {
    return new QuestionResponse(
        entity.getId(), entity.getText(), entity.getType(), entity.getQuiz().getId());
  }
}
