package com.example.lab_8.dto;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
public class RequestDTO {
    private Long id;
    private String clientName;
    private String description;
    private Long operatorId;
    private List<Long> sourceIds;
}
