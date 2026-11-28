package com.example.studyplatform.entity;

import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.base.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Сущность пользователя платформы */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User extends BaseEntity {
  @Column(nullable = false, length = 100)
  private String name;

  @Column(nullable = false, unique = true, length = 150)
  private String email;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private Role role;

  @OneToOne(
      mappedBy = "user",
      fetch = FetchType.LAZY,
      cascade = CascadeType.ALL,
      orphanRemoval = true)
  private Profile profile;

  @OneToMany(mappedBy = "teacher", fetch = FetchType.LAZY)
  private List<Course> coursesTaught = new ArrayList<>();

  @OneToMany(mappedBy = "student", fetch = FetchType.LAZY)
  private List<Enrollment> enrollments = new ArrayList<>();

  @OneToMany(mappedBy = "student", fetch = FetchType.LAZY)
  private List<Submission> submissions = new ArrayList<>();

  @OneToMany(mappedBy = "student", fetch = FetchType.LAZY)
  private List<QuizSubmission> quizSubmissions = new ArrayList<>();

  @OneToMany(mappedBy = "student", fetch = FetchType.LAZY)
  private List<CourseReview> reviews = new ArrayList<>();
}
