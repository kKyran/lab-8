package com.example.lab_8.mapper;
import com.example.lab_8.dto.OperatorDTO;
import com.example.lab_8.entity.Operator;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OperatorMapper {
    OperatorDTO toDto(Operator operator);
    Operator toEntity(OperatorDTO operatorDTO);
}
