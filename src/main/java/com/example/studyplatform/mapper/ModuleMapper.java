package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.ModuleRequest;
import com.example.studyplatform.dto.ModuleResponse;
import com.example.studyplatform.entity.Module;
import org.springframework.stereotype.Component;

/** Маппер модуля */
@Component
public class ModuleMapper {

  public Module toEntity(ModuleRequest request) {
    Module entity = new Module();
    entity.setTitle(request.title());
    entity.setOrderIndex(request.orderIndex());
    entity.setDescription(request.description());
    return entity;
  }

  public ModuleResponse toResponse(Module entity) {
    return new ModuleResponse(
        entity.getId(),
        entity.getTitle(),
        entity.getOrderIndex(),
        entity.getDescription(),
        entity.getCourse().getId());
  }
}
