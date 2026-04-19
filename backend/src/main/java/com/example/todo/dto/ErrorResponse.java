package com.example.todo.dto;

import java.util.List;

public record ErrorResponse(
    int code,
    String message,
    String path,
    String timestamp,
    List<String> details
) {}
