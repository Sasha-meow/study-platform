package com.example.studyplatform.service;

import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.Course;
import com.example.studyplatform.entity.CourseReview;
import com.example.studyplatform.entity.User;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.CourseReviewRepository;
import com.example.studyplatform.repository.EnrollmentRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис отзывов о курсе */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseReviewService {

  private final CourseReviewRepository courseReviewRepository;
  private final EnrollmentRepository enrollmentRepository;
  private final UserService userService;
  private final CourseService courseService;

  @Transactional
  public CourseReview create(Long courseId, CourseReview review) {
    User student = userService.findById(review.getStudent().getId());
    if (student.getRole() != Role.STUDENT) {
      throw new BusinessException("User " + student.getId() + " is not a student");
    }

    Course course = courseService.findById(courseId);

    if (!enrollmentRepository.existsByStudentIdAndCourseId(student.getId(), courseId)) {
      throw new BusinessException(
          "Student " + student.getId() + " is not enrolled in course " + courseId);
    }

    if (courseReviewRepository.existsByCourseIdAndStudentId(courseId, student.getId())) {
      throw new BusinessException(
          "Student " + student.getId() + " already reviewed course " + courseId);
    }

    review.setCourse(course);
    review.setStudent(student);
    return courseReviewRepository.save(review);
  }

  public CourseReview findById(Long id) {
    CourseReview review =
        courseReviewRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("CourseReview with id " + id + " not found"));
    review.getCourse().getTitle();
    review.getStudent().getName();
    return review;
  }

  public List<CourseReview> findByCourseId(Long courseId) {
    List<CourseReview> reviews = courseReviewRepository.findByCourseId(courseId);
    reviews.forEach(
        r -> {
          r.getCourse().getTitle();
          r.getStudent().getName();
        });
    return reviews;
  }

  public List<CourseReview> findByStudentId(Long studentId) {
    List<CourseReview> reviews = courseReviewRepository.findByStudentId(studentId);
    reviews.forEach(
        r -> {
          r.getCourse().getTitle();
          r.getStudent().getName();
        });
    return reviews;
  }

  @Transactional
  public void delete(Long id) {
    CourseReview review = findById(id);
    courseReviewRepository.delete(review);
  }
}
