package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.CourseFullResponse;
import com.example.studyplatform.dto.CourseRequest;
import com.example.studyplatform.dto.CourseResponse;
import com.example.studyplatform.dto.LessonSummaryResponse;
import com.example.studyplatform.dto.ModuleSummaryResponse;
import com.example.studyplatform.entity.Course;
import com.example.studyplatform.entity.Lesson;
import com.example.studyplatform.entity.Module;
import java.util.List;
import org.springframework.stereotype.Component;

/** Маппер курса */
@Component
public class CourseMapper {

  public Course toEntity(CourseRequest request) {
    Course entity = new Course();
    entity.setTitle(request.title());
    entity.setDescription(request.description());
    entity.setDuration(request.duration());
    return entity;
  }

  public CourseResponse toResponse(Course entity) {
    return new CourseResponse(
        entity.getId(),
        entity.getTitle(),
        entity.getDescription(),
        entity.getDuration(),
        entity.getCategory().getId(),
        entity.getCategory().getName(),
        entity.getTeacher().getId(),
        entity.getTeacher().getName(),
        entity.getCreatedAt());
  }

  public CourseFullResponse toFullResponse(Course entity) {
    List<ModuleSummaryResponse> modules =
        entity.getModules().stream().map(this::toModuleSummary).toList();

    return new CourseFullResponse(
        entity.getId(),
        entity.getTitle(),
        entity.getDescription(),
        entity.getDuration(),
        entity.getCategory().getId(),
        entity.getCategory().getName(),
        entity.getTeacher().getId(),
        entity.getTeacher().getName(),
        modules,
        entity.getCreatedAt());
  }

  public ModuleSummaryResponse toModuleSummary(Module module) {
    List<LessonSummaryResponse> lessons =
        module.getLessons().stream().map(this::toLessonSummary).toList();

    return new ModuleSummaryResponse(
        module.getId(), module.getTitle(), module.getOrderIndex(), lessons);
  }

  public LessonSummaryResponse toLessonSummary(Lesson lesson) {
    return new LessonSummaryResponse(lesson.getId(), lesson.getTitle(), lesson.getVideoUrl());
  }
}
