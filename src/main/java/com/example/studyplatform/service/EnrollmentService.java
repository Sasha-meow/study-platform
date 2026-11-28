package com.example.studyplatform.service;

import com.example.studyplatform.constant.EnrollmentStatus;
import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.Course;
import com.example.studyplatform.entity.Enrollment;
import com.example.studyplatform.entity.User;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.EnrollmentRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис записей на курс */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EnrollmentService {

  private final EnrollmentRepository enrollmentRepository;
  private final UserService userService;
  private final CourseService courseService;

  @Transactional
  public Enrollment enroll(Long studentId, Long courseId) {
    User student = userService.findById(studentId);
    if (student.getRole() != Role.STUDENT) {
      throw new BusinessException("User " + studentId + " is not a student");
    }

    Course course = courseService.findById(courseId);

    if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
      throw new BusinessException(
          "Student " + studentId + " is already enrolled in course " + courseId);
    }

    Enrollment enrollment = new Enrollment();
    enrollment.setStudent(student);
    enrollment.setCourse(course);
    enrollment.setStatus(EnrollmentStatus.ACTIVE);
    return enrollmentRepository.save(enrollment);
  }

  public Enrollment findById(Long id) {
    Enrollment enrollment =
        enrollmentRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Enrollment with id " + id + " not found"));
    enrollment.getStudent().getName();
    enrollment.getCourse().getTitle();
    return enrollment;
  }

  public List<Enrollment> findAll(Long courseId, Long studentId) {
    List<Enrollment> enrollments;
    if (courseId != null && studentId != null) {
      enrollments =
          enrollmentRepository.findAll().stream()
              .filter(e -> e.getCourse().getId().equals(courseId))
              .filter(e -> e.getStudent().getId().equals(studentId))
              .toList();
    } else if (courseId != null) {
      enrollments = enrollmentRepository.findByCourseId(courseId);
    } else if (studentId != null) {
      enrollments = enrollmentRepository.findByStudentId(studentId);
    } else {
      enrollments = enrollmentRepository.findAll();
    }
    enrollments.forEach(
        e -> {
          e.getStudent().getName();
          e.getCourse().getTitle();
        });
    return enrollments;
  }

  @Transactional
  public Enrollment updateStatus(Long id, EnrollmentStatus status) {
    Enrollment enrollment = findById(id);
    enrollment.setStatus(status);
    return enrollmentRepository.save(enrollment);
  }

  @Transactional
  public void delete(Long id) {
    Enrollment enrollment = findById(id);
    enrollmentRepository.delete(enrollment);
  }
}
