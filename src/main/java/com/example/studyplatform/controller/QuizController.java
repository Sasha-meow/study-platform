package com.example.studyplatform.controller;

import com.example.studyplatform.dto.*;
import com.example.studyplatform.mapper.AnswerOptionMapper;
import com.example.studyplatform.mapper.QuestionMapper;
import com.example.studyplatform.mapper.QuizMapper;
import com.example.studyplatform.mapper.QuizSubmissionMapper;
import com.example.studyplatform.service.AnswerOptionService;
import com.example.studyplatform.service.QuestionService;
import com.example.studyplatform.service.QuizService;
import com.example.studyplatform.service.QuizSubmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер тестов, вопросов и вариантов ответа */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Quizzes", description = "Quizzes, questions and answer options")
public class QuizController {

  private final QuizService quizService;
  private final QuestionService questionService;
  private final AnswerOptionService answerOptionService;
  private final QuizMapper quizMapper;
  private final QuestionMapper questionMapper;
  private final AnswerOptionMapper answerOptionMapper;
  private final QuizSubmissionService quizSubmissionService;
  private final QuizSubmissionMapper quizSubmissionMapper;

  @PostMapping("/quizzes")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create quiz for module")
  public QuizResponse createQuiz(@Valid @RequestBody QuizRequest request) {
    return quizMapper.toResponse(
        quizService.create(quizMapper.toEntity(request), request.moduleId()));
  }

  @GetMapping("/quizzes")
  @Operation(summary = "List quizzes, optionally filtered by moduleId")
  public List<QuizResponse> findAllQuizzes(@RequestParam(required = false) Long moduleId) {
    return quizService.findAll(moduleId).stream().map(quizMapper::toResponse).toList();
  }

  @GetMapping("/quizzes/{id}")
  @Operation(summary = "Get quiz by id")
  public QuizResponse findQuizById(@PathVariable Long id) {
    return quizMapper.toResponse(quizService.findById(id));
  }

  @PutMapping("/quizzes/{id}")
  @Operation(summary = "Update quiz")
  public QuizResponse updateQuiz(@PathVariable Long id, @Valid @RequestBody QuizRequest request) {
    return quizMapper.toResponse(
        quizService.update(id, quizMapper.toEntity(request), request.moduleId()));
  }

  @DeleteMapping("/quizzes/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete quiz")
  public void deleteQuiz(@PathVariable Long id) {
    quizService.delete(id);
  }

  @PostMapping("/questions")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create question in quiz")
  public QuestionResponse createQuestion(@Valid @RequestBody QuestionRequest request) {
    return questionMapper.toResponse(
        questionService.create(questionMapper.toEntity(request), request.quizId()));
  }

  @GetMapping("/quizzes/{quizId}/questions")
  @Operation(summary = "List questions of quiz")
  public List<QuestionResponse> findQuestions(@PathVariable Long quizId) {
    return questionService.findByQuizId(quizId).stream().map(questionMapper::toResponse).toList();
  }

  @DeleteMapping("/questions/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete question")
  public void deleteQuestion(@PathVariable Long id) {
    questionService.delete(id);
  }

  @PostMapping("/options")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create answer option for question")
  public AnswerOptionResponse createOption(@Valid @RequestBody AnswerOptionRequest request) {
    return answerOptionMapper.toResponse(
        answerOptionService.create(answerOptionMapper.toEntity(request), request.questionId()));
  }

  @GetMapping("/questions/{questionId}/options")
  @Operation(summary = "List answer options of question")
  public List<AnswerOptionResponse> findOptions(@PathVariable Long questionId) {
    return answerOptionService.findByQuestionId(questionId).stream()
        .map(answerOptionMapper::toResponse)
        .toList();
  }

  @DeleteMapping("/options/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete answer option")
  public void deleteOption(@PathVariable Long id) {
    answerOptionService.delete(id);
  }

  @GetMapping("/quizzes/{id}/full")
  @Operation(summary = "Get quiz with questions and options")
  public QuizFullResponse findQuizFull(@PathVariable Long id) {
    return quizMapper.toFullResponse(quizService.findFullById(id));
  }

  @PostMapping("/quizzes/{id}/take")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Take a quiz")
  public QuizSubmissionResponse takeQuiz(
      @PathVariable Long id, @Valid @RequestBody TakeQuizRequest request) {
    return quizSubmissionMapper.toResponse(
        quizSubmissionService.takeQuiz(id, request.studentId(), request.answers()));
  }

  @GetMapping("/quizzes/{id}/results")
  @Operation(summary = "List results of quiz")
  public List<QuizSubmissionResponse> listResults(@PathVariable Long id) {
    return quizSubmissionService.findByQuizId(id).stream()
        .map(quizSubmissionMapper::toResponse)
        .toList();
  }

  @GetMapping("/quiz-results")
  @Operation(summary = "List quiz results by student")
  public List<QuizSubmissionResponse> listResultsByStudent(@RequestParam Long studentId) {
    return quizSubmissionService.findByStudentId(studentId).stream()
        .map(quizSubmissionMapper::toResponse)
        .toList();
  }

  @GetMapping("/quiz-results/{id}")
  @Operation(summary = "Get quiz result by id")
  public QuizSubmissionResponse findResult(@PathVariable Long id) {
    return quizSubmissionMapper.toResponse(quizSubmissionService.findById(id));
  }
}
