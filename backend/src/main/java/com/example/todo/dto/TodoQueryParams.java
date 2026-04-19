package com.example.todo.dto;

import com.example.todo.entity.Priority;
import com.example.todo.entity.TodoStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class TodoQueryParams {
    private String q;
    private TodoStatus status;
    private Priority priority;
    private Long categoryId;
    private List<Long> tagIds;
    private String sort = "createdAt";
    private String order = "desc";
    private int page = 0;
    private int size = 20;
}
