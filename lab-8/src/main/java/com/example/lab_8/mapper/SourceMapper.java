package com.example.lab_8.mapper;
import com.example.lab_8.dto.SourceDTO;
import com.example.lab_8.entity.Source;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SourceMapper {
    SourceDTO toDto(Source source);
    Source toEntity(SourceDTO sourceDTO);
}