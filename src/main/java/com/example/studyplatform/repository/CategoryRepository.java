package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Category;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория категорий курсов */
public interface CategoryRepository extends JpaRepository<Category, Long> {

  Optional<Category> findByName(String name);

  boolean existsByName(String name);
}
