package com.example.todo.mapper;

import com.example.todo.dto.TagCreateRequest;
import com.example.todo.dto.TagDto;
import com.example.todo.entity.Tag;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TagMapper {
    TagDto toDto(Tag t);
    Tag toEntity(TagCreateRequest r);
}
