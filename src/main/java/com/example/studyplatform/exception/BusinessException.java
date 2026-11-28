package com.example.studyplatform.exception;

/** Исключение: нарушение бизнес-правила */
public class BusinessException extends RuntimeException {

  public BusinessException(String message) {
    super(message);
  }
}
