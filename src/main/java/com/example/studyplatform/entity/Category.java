package com.example.studyplatform.entity;

import com.example.studyplatform.entity.base.BaseEntity;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Сущность категории курса */
@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
public class Category extends BaseEntity {

  @Column(nullable = false, unique = true, length = 100)
  private String name;

  @OneToMany(mappedBy = "category", fetch = FetchType.LAZY)
  private List<Course> courses = new ArrayList<>();
}
