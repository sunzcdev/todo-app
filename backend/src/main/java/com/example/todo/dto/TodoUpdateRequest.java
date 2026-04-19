package com.example.todo.dto;

import com.example.todo.entity.Priority;
import com.example.todo.entity.TodoStatus;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class TodoUpdateRequest {
    @Size(max = 200)
    private String title;
    @Size(max = 5000)
    private String description;
    private TodoStatus status;
    private Priority priority;
    private LocalDateTime dueDate;
    private Long categoryId;
    @Size(max = 10)
    private List<Long> tagIds;
}
