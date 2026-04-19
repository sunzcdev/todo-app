package com.example.todo.mapper;

import com.example.todo.dto.CategoryCreateRequest;
import com.example.todo.dto.CategoryDto;
import com.example.todo.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryDto toDto(Category c);
    Category toEntity(CategoryCreateRequest r);
}
