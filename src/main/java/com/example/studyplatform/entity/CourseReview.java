package com.example.studyplatform.entity;

import com.example.studyplatform.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Сущность отзыва студента о курсе */
@Entity
@Table(name = "course_reviews")
@Getter
@Setter
@NoArgsConstructor
public class CourseReview extends BaseEntity {

  @Column(nullable = false)
  private Integer rating;

  @Column(length = 2000)
  private String comment;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "course_id", nullable = false)
  private Course course;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "student_id", nullable = false)
  private User student;
}
