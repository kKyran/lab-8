package com.example.lab_8.service;
import com.example.lab_8.dto.RequestDTO;
import com.example.lab_8.entity.Operator;
import com.example.lab_8.entity.Request;
import com.example.lab_8.entity.Source;
import com.example.lab_8.mapper.RequestMapper;
import com.example.lab_8.repository.OperatorRepository;
import com.example.lab_8.repository.RequestRepository;
import com.example.lab_8.repository.SourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RequestService {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private OperatorRepository operatorRepository;

    @Autowired
    private SourceRepository sourceRepository;

    @Autowired
    private RequestMapper requestMapper;

    public List<RequestDTO> findAll() {
        return requestRepository.findAll().stream()
                .map(requestMapper::toDto)
                .collect(Collectors.toList());
    }

    public RequestDTO findById(Long id) {
        return requestRepository.findById(id)
                .map(requestMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Request not found with id: " + id));
    }

    public RequestDTO save(RequestDTO requestDTO) {
        Request request = requestMapper.toEntity(requestDTO);
        request.setId(null); // Ensure creation

        // Load and attach Operator
        Operator operator = operatorRepository.findById(requestDTO.getOperatorId())
                .orElseThrow(() -> new RuntimeException("Operator not found with id: " + requestDTO.getOperatorId()));
        request.setOperator(operator);

        // Load and attach Sources
        Set<Source> sources = sourceRepository.findAllById(requestDTO.getSourceIds()).stream().collect(Collectors.toSet());
        if (sources.size() != requestDTO.getSourceIds().size()) {
            throw new RuntimeException("One or more Sources not found.");
        }
        request.setSources(sources);

        return requestMapper.toDto(requestRepository.save(request));
    }

    public RequestDTO update(Long id, RequestDTO requestDTO) {
        Request existingRequest = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found with id: " + id));

        existingRequest.setClientName(requestDTO.getClientName());
        existingRequest.setDescription(requestDTO.getDescription());

        // Update Operator
        Operator operator = operatorRepository.findById(requestDTO.getOperatorId())
                .orElseThrow(() -> new RuntimeException("Operator not found with id: " + requestDTO.getOperatorId()));
        existingRequest.setOperator(operator);

        // Update Sources
        Set<Source> sources = sourceRepository.findAllById(requestDTO.getSourceIds()).stream().collect(Collectors.toSet());
        if (sources.size() != requestDTO.getSourceIds().size()) {
            throw new RuntimeException("One or more Sources not found.");
        }
        existingRequest.setSources(sources);

        return requestMapper.toDto(requestRepository.save(existingRequest));
    }

    public void deleteById(Long id) {
        if (!requestRepository.existsById(id)) {
            throw new RuntimeException("Request not found with id: " + id);
        }
        requestRepository.deleteById(id);
    }
}