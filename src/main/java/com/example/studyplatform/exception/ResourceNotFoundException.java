package com.example.studyplatform.exception;

/** Исключение: сущность не найдена */
public class ResourceNotFoundException extends RuntimeException {

  public ResourceNotFoundException(String message) {
    super(message);
  }
}
