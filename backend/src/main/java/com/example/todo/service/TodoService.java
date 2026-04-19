package com.example.todo.service;

import com.example.todo.dto.*;
import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoStatus;
import com.example.todo.exception.BusinessException;
import com.example.todo.exception.ResourceNotFoundException;
import com.example.todo.mapper.TodoMapper;
import com.example.todo.repository.CategoryRepository;
import com.example.todo.repository.TagRepository;
import com.example.todo.repository.TodoRepository;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final TodoMapper todoMapper;

    @Transactional(readOnly = true)
    public PageResponse<TodoDto> findAll(TodoQueryParams params) {
        var spec = buildSpec(params);
        var sortDir = "asc".equalsIgnoreCase(params.getOrder())
            ? Sort.Direction.ASC : Sort.Direction.DESC;
        var sortField = ALLOWED_SORT_FIELDS.contains(params.getSort()) ? params.getSort() : "createdAt";
        var sort = Sort.by(sortDir, sortField);
        var pageSize = Math.min(params.getSize(), 100);
        var pageable = PageRequest.of(params.getPage(), pageSize, sort);
        var page = todoRepository.findAll(spec, pageable);
        var content = page.getContent().stream()
            .map(todoMapper::toDto)
            .collect(Collectors.toList());
        return new PageResponse<>(content, page.getTotalElements(),
            page.getTotalPages(), page.getNumber(), page.getSize());
    }

    @Transactional(readOnly = true)
    public TodoDto findById(Long id) {
        return todoRepository.findById(id)
            .map(todoMapper::toDto)
            .orElseThrow(() -> new ResourceNotFoundException("Todo not found: " + id));
    }

    public TodoDto create(TodoCreateRequest req) {
        if (req.tagIds() != null && req.tagIds().size() > 10) {
            throw new BusinessException("A todo can have at most 10 tags");
        }
        var todo = todoMapper.toEntity(req);
        if (todo.getStatus() == null) todo.setStatus(TodoStatus.PENDING);
        if (todo.getPriority() == null) todo.setPriority(com.example.todo.entity.Priority.MEDIUM);
        if (req.categoryId() != null) {
            var category = categoryRepository.findById(req.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + req.categoryId()));
            todo.setCategory(category);
        }
        if (req.tagIds() != null && !req.tagIds().isEmpty()) {
            var tags = tagRepository.findAllByIdIn(req.tagIds());
            todo.setTags(tags);
        }
        return todoMapper.toDto(todoRepository.save(todo));
    }

    public TodoDto update(Long id, TodoUpdateRequest req) {
        var todo = todoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Todo not found: " + id));
        if (req.getTagIds() != null && req.getTagIds().size() > 10) {
            throw new BusinessException("A todo can have at most 10 tags");
        }
        todoMapper.updateEntity(req, todo);
        // categoryId: null means clear, non-null means set
        if (req.getCategoryId() != null) {
            var category = categoryRepository.findById(req.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + req.getCategoryId()));
            todo.setCategory(category);
        } else {
            todo.setCategory(null);
        }
        if (req.getTagIds() != null) {
            var tags = tagRepository.findAllByIdIn(req.getTagIds());
            todo.setTags(tags);
        }
        return todoMapper.toDto(todoRepository.save(todo));
    }

    public void delete(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Todo not found: " + id);
        }
        todoRepository.deleteById(id);
    }

    public TodoDto toggleStatus(Long id) {
        var todo = todoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Todo not found: " + id));
        if (todo.getStatus() == TodoStatus.PENDING) {
            todo.setStatus(TodoStatus.COMPLETED);
            todo.setCompletedAt(java.time.LocalDateTime.now());
        } else {
            todo.setStatus(TodoStatus.PENDING);
            todo.setCompletedAt(null);
        }
        return todoMapper.toDto(todoRepository.save(todo));
    }

    private static final java.util.Set<String> ALLOWED_SORT_FIELDS =
        java.util.Set.of("createdAt", "updatedAt", "dueDate", "priority", "title");

    private Specification<Todo> buildSpec(TodoQueryParams params) {
        List<Specification<Todo>> specs = new ArrayList<>();

        if (params.getQ() != null && !params.getQ().isBlank()) {
            String pattern = "%" + params.getQ().toLowerCase() + "%";
            specs.add((root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("title")), pattern),
                cb.like(cb.lower(root.get("description")), pattern)
            ));
        }
        if (params.getStatus() != null) {
            specs.add((root, query, cb) -> cb.equal(root.get("status"), params.getStatus()));
        }
        if (params.getPriority() != null) {
            specs.add((root, query, cb) -> cb.equal(root.get("priority"), params.getPriority()));
        }
        if (params.getCategoryId() != null) {
            specs.add((root, query, cb) -> cb.equal(root.get("category").get("id"), params.getCategoryId()));
        }
        if (params.getTagIds() != null && !params.getTagIds().isEmpty()) {
            specs.add((root, query, cb) -> {
                query.distinct(true);
                Join<Object, Object> tags = root.join("tags", JoinType.INNER);
                return tags.get("id").in(params.getTagIds());
            });
        }

        return specs.stream().reduce(Specification::and).orElse(null);
    }
}
