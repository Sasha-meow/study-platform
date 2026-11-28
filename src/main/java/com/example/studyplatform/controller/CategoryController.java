package com.example.studyplatform.controller;

import com.example.studyplatform.dto.CategoryRequest;
import com.example.studyplatform.dto.CategoryResponse;
import com.example.studyplatform.mapper.CategoryMapper;
import com.example.studyplatform.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер категорий курсов */
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@Tag(name = "Categories", description = "Course categories")
public class CategoryController {

  private final CategoryService categoryService;
  private final CategoryMapper categoryMapper;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create category")
  public CategoryResponse create(@Valid @RequestBody CategoryRequest request) {
    return categoryMapper.toResponse(categoryService.create(categoryMapper.toEntity(request)));
  }

  @GetMapping
  @Operation(summary = "List all categories")
  public List<CategoryResponse> findAll() {
    return categoryService.findAll().stream().map(categoryMapper::toResponse).toList();
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get category by id")
  public CategoryResponse findById(@PathVariable Long id) {
    return categoryMapper.toResponse(categoryService.findById(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update category")
  public CategoryResponse update(
      @PathVariable Long id, @Valid @RequestBody CategoryRequest request) {
    return categoryMapper.toResponse(categoryService.update(id, categoryMapper.toEntity(request)));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete category")
  public void delete(@PathVariable Long id) {
    categoryService.delete(id);
  }
}
