package com.example.studyplatform.service;

import com.example.studyplatform.entity.Assignment;
import com.example.studyplatform.entity.Lesson;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.AssignmentRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис заданий */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AssignmentService {

  private final AssignmentRepository assignmentRepository;
  private final LessonService lessonService;

  @Transactional
  public Assignment create(Assignment assignment, Long lessonId) {
    Lesson lesson = lessonService.findById(lessonId);
    assignment.setLesson(lesson);
    return assignmentRepository.save(assignment);
  }

  public Assignment findById(Long id) {
    Assignment assignment =
        assignmentRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Assignment with id " + id + " not found"));
    assignment.getLesson().getTitle();
    return assignment;
  }

  public List<Assignment> findAll(Long lessonId) {
    List<Assignment> assignments =
        (lessonId != null)
            ? assignmentRepository.findByLessonId(lessonId)
            : assignmentRepository.findAll();
    assignments.forEach(a -> a.getLesson().getTitle());
    return assignments;
  }

  @Transactional
  public Assignment update(Long id, Assignment patch, Long lessonId) {
    Assignment existing = findById(id);

    if (lessonId != null) {
      Lesson lesson = lessonService.findById(lessonId);
      existing.setLesson(lesson);
    }

    existing.setTitle(patch.getTitle());
    existing.setDescription(patch.getDescription());
    existing.setDueDate(patch.getDueDate());
    existing.setMaxScore(patch.getMaxScore());
    return assignmentRepository.save(existing);
  }

  @Transactional
  public void delete(Long id) {
    Assignment assignment = findById(id);
    if (!assignment.getSubmissions().isEmpty()) {
      throw new BusinessException("Cannot delete assignment: assignment has submissions");
    }
    assignmentRepository.delete(assignment);
  }
}
