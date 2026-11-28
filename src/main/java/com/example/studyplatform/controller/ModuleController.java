package com.example.studyplatform.controller;

import com.example.studyplatform.dto.ModuleRequest;
import com.example.studyplatform.dto.ModuleResponse;
import com.example.studyplatform.mapper.ModuleMapper;
import com.example.studyplatform.service.ModuleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** REST-контроллер модулей курса */
@RestController
@RequestMapping("/api/modules")
@RequiredArgsConstructor
@Tag(name = "Modules", description = "Course modules")
public class ModuleController {

  private final ModuleService moduleService;
  private final ModuleMapper moduleMapper;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create module in course")
  public ModuleResponse create(@Valid @RequestBody ModuleRequest request) {
    return moduleMapper.toResponse(
        moduleService.create(moduleMapper.toEntity(request), request.courseId()));
  }

  @GetMapping
  @Operation(summary = "List all modules, optionally filtered by courseId")
  public List<ModuleResponse> findAll(@RequestParam(required = false) Long courseId) {
    List<com.example.studyplatform.entity.Module> modules =
        (courseId != null) ? moduleService.findByCourseId(courseId) : moduleService.findAll();
    return modules.stream().map(moduleMapper::toResponse).toList();
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get module by id")
  public ModuleResponse findById(@PathVariable Long id) {
    return moduleMapper.toResponse(moduleService.findById(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update module")
  public ModuleResponse update(@PathVariable Long id, @Valid @RequestBody ModuleRequest request) {
    return moduleMapper.toResponse(
        moduleService.update(id, moduleMapper.toEntity(request), request.courseId()));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Delete module")
  public void delete(@PathVariable Long id) {
    moduleService.delete(id);
  }
}
