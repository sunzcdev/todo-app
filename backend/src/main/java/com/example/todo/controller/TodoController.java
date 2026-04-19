package com.example.todo.controller;

import com.example.todo.dto.*;
import com.example.todo.service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @GetMapping
    public ResponseEntity<PageResponse<TodoDto>> findAll(@ModelAttribute TodoQueryParams params) {
        return ResponseEntity.ok(todoService.findAll(params));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TodoDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<TodoDto> create(@Valid @RequestBody TodoCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(todoService.create(req));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TodoDto> update(@PathVariable Long id,
                                           @Valid @RequestBody TodoUpdateRequest req) {
        return ResponseEntity.ok(todoService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        todoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/toggle")
    public ResponseEntity<TodoDto> toggle(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.toggleStatus(id));
    }
}
