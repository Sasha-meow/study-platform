package com.example.studyplatform.repository;

import com.example.studyplatform.entity.Profile;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория профилей пользователей */
public interface ProfileRepository extends JpaRepository<Profile, Long> {

  Optional<Profile> findByUserId(Long userId);

  boolean existsByUserId(Long userId);
}
