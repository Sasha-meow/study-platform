package com.example.studyplatform.mapper;

import com.example.studyplatform.dto.CategoryRequest;
import com.example.studyplatform.dto.CategoryResponse;
import com.example.studyplatform.entity.Category;
import org.springframework.stereotype.Component;

/** Маппер категории */
@Component
public class CategoryMapper {

  public Category toEntity(CategoryRequest request) {
    Category entity = new Category();
    entity.setName(request.name());
    return entity;
  }

  public CategoryResponse toResponse(Category entity) {
    return new CategoryResponse(entity.getId(), entity.getName());
  }
}
