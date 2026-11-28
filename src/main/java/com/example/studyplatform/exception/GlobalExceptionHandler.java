package com.example.studyplatform.exception;

import com.example.studyplatform.dto.ErrorResponse;
import java.time.LocalDateTime;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Глобальный обработчик исключений */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException error) {
    log.warn("[ERROR] Not found: {}", error.getMessage());
    return buildResponse(HttpStatus.NOT_FOUND, error.getMessage());
  }

  @ExceptionHandler(BusinessException.class)
  public ResponseEntity<ErrorResponse> handleBusiness(BusinessException error) {
    log.warn("[ERROR] Business rule violated: {}", error.getMessage());
    return buildResponse(HttpStatus.CONFLICT, error.getMessage());
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException error) {
    String message =
        error.getBindingResult().getFieldErrors().stream()
            .map(err -> err.getField() + ": " + err.getDefaultMessage())
            .collect(Collectors.joining("; "));
    log.warn("[ERROR] Validation error: {}", message);
    return buildResponse(HttpStatus.BAD_REQUEST, message);
  }

  @ExceptionHandler(HttpMessageNotReadableException.class)
  public ResponseEntity<ErrorResponse> handleInvalidFormat(HttpMessageNotReadableException error) {
    log.warn("[ERROR] Invalid request format: {}", error.getMessage());
    return buildResponse(HttpStatus.BAD_REQUEST, "Invalid JSON request format");
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException error) {
    log.warn("[ERROR] Bad request: {}", error.getMessage());
    return buildResponse(HttpStatus.BAD_REQUEST, error.getMessage());
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleOther(Exception error) {
    log.error("[ERROR] Internal error", error);
    return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error");
  }

  private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, String message) {
    ErrorResponse body =
        new ErrorResponse(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message);
    return ResponseEntity.status(status).body(body);
  }
}
