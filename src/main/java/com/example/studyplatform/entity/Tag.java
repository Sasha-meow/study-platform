package com.example.studyplatform.entity;

import com.example.studyplatform.entity.base.BaseEntity;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Сущность тега для курса */
@Entity
@Table(name = "tags")
@Getter
@Setter
@NoArgsConstructor
public class Tag extends BaseEntity {

  @Column(nullable = false, unique = true, length = 50)
  private String name;

  @ManyToMany(mappedBy = "tags", fetch = FetchType.LAZY)
  private Set<Course> courses = new HashSet<>();
}
