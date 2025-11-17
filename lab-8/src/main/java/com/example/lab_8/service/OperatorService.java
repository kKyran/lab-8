package com.example.lab_8.service;
import com.example.lab_8.dto.OperatorDTO;
import com.example.lab_8.entity.Operator;
import com.example.lab_8.mapper.OperatorMapper;
import com.example.lab_8.repository.OperatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OperatorService {

    @Autowired
    private OperatorRepository operatorRepository;

    @Autowired
    private OperatorMapper operatorMapper;

    public List<OperatorDTO> findAll() {
        return operatorRepository.findAll().stream()
                .map(operatorMapper::toDto)
                .collect(Collectors.toList());
    }

    public OperatorDTO findById(Long id) {
        return operatorRepository.findById(id)
                .map(operatorMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Operator not found with id: " + id));
    }

    public OperatorDTO save(OperatorDTO operatorDTO) {
        Operator operator = operatorMapper.toEntity(operatorDTO);
        operator.setId(null); // Ensure creation
        return operatorMapper.toDto(operatorRepository.save(operator));
    }

    public OperatorDTO update(Long id, OperatorDTO operatorDTO) {
        Operator existingOperator = operatorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Operator not found with id: " + id));

        existingOperator.setName(operatorDTO.getName());
        existingOperator.setPhone(operatorDTO.getPhone());

        return operatorMapper.toDto(operatorRepository.save(existingOperator));
    }

    public void deleteById(Long id) {
        if (!operatorRepository.existsById(id)) {
            throw new RuntimeException("Operator not found with id: " + id);
        }
        operatorRepository.deleteById(id);
    }
}
