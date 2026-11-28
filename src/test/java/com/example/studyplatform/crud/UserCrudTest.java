package com.example.studyplatform.crud;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.studyplatform.constant.Role;
import com.example.studyplatform.entity.User;
import com.example.studyplatform.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class UserCrudTest {

  @Autowired private UserRepository userRepository;

  @Test
  void shouldCreateAndFindUser() {
    User user = new User();
    user.setName("Ivan");
    user.setEmail("crud.ivan@example.com");
    user.setRole(Role.STUDENT);
    User saved = userRepository.save(user);

    assertThat(saved.getId()).isNotNull();
    assertThat(userRepository.findByEmail("crud.ivan@example.com"))
        .isPresent()
        .get()
        .extracting(User::getName)
        .isEqualTo("Ivan");
  }
}
