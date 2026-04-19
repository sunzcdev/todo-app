package com.example.todo.dto;

import com.example.todo.entity.Priority;
import com.example.todo.entity.TodoStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

public record TodoCreateRequest(
    @NotBlank @Size(max = 200) String title,
    @Size(max = 5000) String description,
    TodoStatus status,
    Priority priority,
    LocalDateTime dueDate,
    Long categoryId,
    @Size(max = 10) List<Long> tagIds
) {}
