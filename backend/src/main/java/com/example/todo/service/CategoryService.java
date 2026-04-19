package com.example.todo.service;

import com.example.todo.dto.CategoryCreateRequest;
import com.example.todo.dto.CategoryDto;
import com.example.todo.exception.BusinessException;
import com.example.todo.exception.ResourceNotFoundException;
import com.example.todo.mapper.CategoryMapper;
import com.example.todo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Transactional(readOnly = true)
    public List<CategoryDto> findAll() {
        return categoryRepository.findAll().stream()
            .map(categoryMapper::toDto)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CategoryDto findById(Long id) {
        return categoryRepository.findById(id)
            .map(categoryMapper::toDto)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + id));
    }

    public CategoryDto create(CategoryCreateRequest req) {
        if (categoryRepository.existsByName(req.name())) {
            throw new BusinessException("Category name already exists: " + req.name());
        }
        var entity = categoryMapper.toEntity(req);
        return categoryMapper.toDto(categoryRepository.save(entity));
    }

    public CategoryDto update(Long id, CategoryCreateRequest req) {
        var entity = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + id));
        if (categoryRepository.existsByNameAndIdNot(req.name(), id)) {
            throw new BusinessException("Category name already exists: " + req.name());
        }
        entity.setName(req.name());
        if (req.color() != null) {
            entity.setColor(req.color());
        }
        return categoryMapper.toDto(categoryRepository.save(entity));
    }

    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found: " + id);
        }
        categoryRepository.clearCategoryFromTodos(id);
        categoryRepository.deleteById(id);
    }
}
