package com.example.todo.dto;

import java.time.LocalDateTime;

public record CategoryDto(
    Long id,
    String name,
    String color,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
