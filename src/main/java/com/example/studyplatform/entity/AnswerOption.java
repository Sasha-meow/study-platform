package com.example.studyplatform.entity;

import com.example.studyplatform.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Сущность варианта ответа на вопрос */
@Entity
@Table(name = "answer_options")
@Getter
@Setter
@NoArgsConstructor
public class AnswerOption extends BaseEntity {

  @Column(nullable = false, length = 500)
  private String text;

  @Column(name = "is_correct", nullable = false)
  private boolean isCorrect;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "question_id", nullable = false)
  private Question question;
}
