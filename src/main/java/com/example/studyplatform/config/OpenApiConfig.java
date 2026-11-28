package com.example.studyplatform.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Конфигурация Swagger */
@Configuration
public class OpenApiConfig {

  @Bean
  public OpenAPI studyPlatformOpenAPI() {
    return new OpenAPI()
        .info(
            new Info()
                .title("Study Platform API")
                .description("Learning platform: courses, assignments, quizzes")
                .version("1.0.0"));
  }
}
