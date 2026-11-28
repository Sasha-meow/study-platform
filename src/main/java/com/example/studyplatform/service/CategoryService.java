package com.example.studyplatform.service;

import com.example.studyplatform.entity.Category;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.CategoryRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис категорий курсов */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {

  private final CategoryRepository categoryRepository;

  @Transactional
  public Category create(Category category) {
    String name = category.getName();
    if (categoryRepository.existsByName(name)) {
      throw new BusinessException("Category with name " + name + " already exists");
    }

    return categoryRepository.save(category);
  }

  public Category findById(Long id) {
    return categoryRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Category with id " + id + " not found"));
  }

  public List<Category> findAll() {
    return categoryRepository.findAll();
  }

  @Transactional
  public Category update(Long id, Category patch) {
    Category currentCategory = findById(id);
    String newName = patch.getName();

    if (!currentCategory.getName().equals(newName) && categoryRepository.existsByName(newName)) {
      throw new BusinessException("Category with name " + newName + " already exists");
    }
    currentCategory.setName(newName);

    return categoryRepository.save(currentCategory);
  }

  @Transactional
  public void delete(Long id) {
    Category currentCategory = findById(id);
    if (!currentCategory.getCourses().isEmpty()) {
      throw new BusinessException("Cannot delete category: category has courses");
    }
    categoryRepository.delete(currentCategory);
  }
}
