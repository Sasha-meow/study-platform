package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Tag;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория тегов */
public interface TagRepository extends JpaRepository<Tag, Long> {

  Optional<Tag> findByName(String name);

  boolean existsByName(String name);
}
