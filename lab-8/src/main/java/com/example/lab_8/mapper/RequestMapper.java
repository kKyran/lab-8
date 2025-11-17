package com.example.lab_8.mapper;
import com.example.lab_8.dto.RequestDTO;
import com.example.lab_8.entity.Request;
import com.example.lab_8.entity.Source;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface RequestMapper {

    // Map Entity to DTO
    @Mapping(target = "operatorId", source = "operator.id")
    @Mapping(target = "sourceIds", expression = "java(mapSourcesToIds(request.getSources()))")
    RequestDTO toDto(Request request);

    // Map DTO to Entity (excluding complex relationships)
    // The service layer handles setting Operator and Sources based on Ids
    @Mapping(target = "operator", ignore = true)
    @Mapping(target = "sources", ignore = true)
    Request toEntity(RequestDTO requestDTO);

    default List<Long> mapSourcesToIds(Set<Source> sources) {
        if (sources == null) {
            return List.of();
        }
        return sources.stream().map(Source::getId).collect(Collectors.toList());
    }
}