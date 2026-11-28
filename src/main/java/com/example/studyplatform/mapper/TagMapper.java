package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.TagRequest;
import com.example.studyplatform.dto.TagResponse;
import com.example.studyplatform.entity.Tag;
import org.springframework.stereotype.Component;

/** Маппер тега */
@Component
public class TagMapper {

  public Tag toEntity(TagRequest request) {
    Tag entity = new Tag();
    entity.setName(request.name());
    return entity;
  }

  public TagResponse toResponse(Tag entity) {
    return new TagResponse(entity.getId(), entity.getName());
  }
}
