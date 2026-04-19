package com.example.todo.mapper;

import com.example.todo.dto.TodoCreateRequest;
import com.example.todo.dto.TodoDto;
import com.example.todo.dto.TodoUpdateRequest;
import com.example.todo.entity.Todo;
import org.mapstruct.*;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TodoMapper {

    @Mapping(source = "category", target = "category")
    @Mapping(source = "tags", target = "tags")
    TodoDto toDto(Todo t);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "tags", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "completedAt", ignore = true)
    Todo toEntity(TodoCreateRequest r);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "tags", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "completedAt", ignore = true)
    void updateEntity(TodoUpdateRequest r, @MappingTarget Todo todo);
}
