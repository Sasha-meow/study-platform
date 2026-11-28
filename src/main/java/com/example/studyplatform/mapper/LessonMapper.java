package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.LessonRequest;
import com.example.studyplatform.dto.LessonResponse;
import com.example.studyplatform.entity.Lesson;
import org.springframework.stereotype.Component;

/** Маппер урока */
@Component
public class LessonMapper {

  public Lesson toEntity(LessonRequest request) {
    Lesson entity = new Lesson();
    entity.setTitle(request.title());
    entity.setContent(request.content());
    entity.setVideoUrl(request.videoUrl());
    return entity;
  }

  public LessonResponse toResponse(Lesson entity) {
    return new LessonResponse(
        entity.getId(),
        entity.getTitle(),
        entity.getContent(),
        entity.getVideoUrl(),
        entity.getModule().getId());
  }
}
