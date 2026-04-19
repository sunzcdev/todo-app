package com.example.todo.dto;

import com.example.todo.entity.Priority;
import com.example.todo.entity.TodoStatus;

import java.time.LocalDateTime;
import java.util.List;

public record TodoDto(
    Long id,
    String title,
    String description,
    TodoStatus status,
    Priority priority,
    LocalDateTime dueDate,
    LocalDateTime completedAt,
    CategoryDto category,
    List<TagDto> tags,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
