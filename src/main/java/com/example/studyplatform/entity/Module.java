package com.example.studyplatform.entity;

import com.example.studyplatform.entity.base.BaseEntity;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Сущность модуля курса */
@Entity
@Table(name = "modules")
@Getter
@Setter
@NoArgsConstructor
public class Module extends BaseEntity {

  @Column(nullable = false, length = 200)
  private String title;

  @Column(name = "order_index", nullable = false)
  private Integer orderIndex;

  @Column(length = 1000)
  private String description;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "course_id", nullable = false)
  private Course course;

  @OneToMany(
      mappedBy = "module",
      fetch = FetchType.LAZY,
      cascade = CascadeType.ALL,
      orphanRemoval = true)
  private List<Lesson> lessons = new ArrayList<>();

  @OneToOne(
      mappedBy = "module",
      fetch = FetchType.LAZY,
      cascade = CascadeType.ALL,
      orphanRemoval = true)
  private Quiz quiz;
}
