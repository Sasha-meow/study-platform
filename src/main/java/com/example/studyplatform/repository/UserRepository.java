package com.example.studyplatform.repository;

import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Сущность репозитория пользователей */
public interface UserRepository extends JpaRepository<User, Long> {

  Optional<User> findByEmail(String email);

  boolean existsByEmail(String email);

  List<User> findByRole(Role role);
}
