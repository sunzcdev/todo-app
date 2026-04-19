package com.example.todo.dto;

import java.time.LocalDateTime;

public record TagDto(
    Long id,
    String name,
    String color,
    LocalDateTime createdAt
) {}
