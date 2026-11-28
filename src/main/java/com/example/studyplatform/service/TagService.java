package com.example.studyplatform.service;

import com.example.studyplatform.entity.Tag;
import com.example.studyplatform.exception.BusinessException;
import com.example.studyplatform.exception.ResourceNotFoundException;
import com.example.studyplatform.repository.TagRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Сервис тегов */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TagService {

  private final TagRepository tagRepository;

  @Transactional
  public Tag create(Tag tag) {
    String name = tag.getName();
    if (tagRepository.existsByName(name)) {
      throw new BusinessException("Tag with name " + name + " already exists");
    }
    return tagRepository.save(tag);
  }

  public Tag findById(Long id) {
    return tagRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Tag with id " + id + " not found"));
  }

  public List<Tag> findAll() {
    return tagRepository.findAll();
  }

  @Transactional
  public Tag update(Long id, Tag patch) {
    Tag currentTag = findById(id);
    String newName = patch.getName();

    if (!currentTag.getName().equals(newName) && tagRepository.existsByName(newName)) {
      throw new BusinessException("Tag with name " + newName + " already exists");
    }
    currentTag.setName(newName);

    return tagRepository.save(currentTag);
  }

  @Transactional
  public void delete(Long id) {
    Tag tag = findById(id);
    if (!tag.getCourses().isEmpty()) {
      throw new BusinessException("Cannot delete tag: tag is used by courses");
    }

    tagRepository.delete(tag);
  }
}
