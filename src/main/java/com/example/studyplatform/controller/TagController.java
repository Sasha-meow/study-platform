package com.example.studyplatform.controller;

import com.example.studyplatform.dto.TagRequest;
import com.example.studyplatform.dto.TagResponse;
import com.example.studyplatform.mapper.TagMapper;
import com.example.studyplatform.service.TagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер тегов */
@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
@Tag(name = "Tags", description = "Course tags")
public class TagController {

  private final TagService tagService;
  private final TagMapper tagMapper;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create tag")
  public TagResponse create(@Valid @RequestBody TagRequest request) {
    return tagMapper.toResponse(tagService.create(tagMapper.toEntity(request)));
  }

  @GetMapping
  @Operation(summary = "List all tags")
  public List<TagResponse> findAll() {
    return tagService.findAll().stream().map(tagMapper::toResponse).toList();
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get tag by id")
  public TagResponse findById(@PathVariable Long id) {
    return tagMapper.toResponse(tagService.findById(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update tag")
  public TagResponse update(@PathVariable Long id, @Valid @RequestBody TagRequest request) {
    return tagMapper.toResponse(tagService.update(id, tagMapper.toEntity(request)));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete tag")
  public void delete(@PathVariable Long id) {
    tagService.delete(id);
  }
}
