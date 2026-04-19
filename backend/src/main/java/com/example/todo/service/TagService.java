package com.example.todo.service;

import com.example.todo.dto.TagCreateRequest;
import com.example.todo.dto.TagDto;
import com.example.todo.exception.BusinessException;
import com.example.todo.exception.ResourceNotFoundException;
import com.example.todo.mapper.TagMapper;
import com.example.todo.repository.TagRepository;
import com.example.todo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class TagService {

    private final TagRepository tagRepository;
    private final TagMapper tagMapper;
    private final TodoRepository todoRepository;

    @Transactional(readOnly = true)
    public List<TagDto> findAll() {
        return tagRepository.findAll().stream()
            .map(tagMapper::toDto)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TagDto findById(Long id) {
        return tagRepository.findById(id)
            .map(tagMapper::toDto)
            .orElseThrow(() -> new ResourceNotFoundException("Tag not found: " + id));
    }

    public TagDto create(TagCreateRequest req) {
        if (tagRepository.existsByName(req.name())) {
            throw new BusinessException("Tag name already exists: " + req.name());
        }
        var entity = tagMapper.toEntity(req);
        return tagMapper.toDto(tagRepository.save(entity));
    }

    public TagDto update(Long id, TagCreateRequest req) {
        var entity = tagRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Tag not found: " + id));
        if (tagRepository.existsByNameAndIdNot(req.name(), id)) {
            throw new BusinessException("Tag name already exists: " + req.name());
        }
        entity.setName(req.name());
        if (req.color() != null) {
            entity.setColor(req.color());
        }
        return tagMapper.toDto(tagRepository.save(entity));
    }

    public void delete(Long id) {
        var tag = tagRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Tag not found: " + id));
        // Remove tag from all associated todos before deleting
        var todos = todoRepository.findAll();
        for (var todo : todos) {
            todo.getTags().remove(tag);
        }
        todoRepository.saveAll(todos);
        tagRepository.delete(tag);
    }
}
