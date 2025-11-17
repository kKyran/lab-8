package com.example.lab_8.service;
import com.example.lab_8.dto.SourceDTO;
import com.example.lab_8.entity.Source;
import com.example.lab_8.mapper.SourceMapper;
import com.example.lab_8.repository.SourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SourceService {

    @Autowired
    private SourceRepository sourceRepository;

    @Autowired
    private SourceMapper sourceMapper;

    public List<SourceDTO> findAll() {
        return sourceRepository.findAll().stream()
                .map(sourceMapper::toDto)
                .collect(Collectors.toList());
    }

    public SourceDTO findById(Long id) {
        return sourceRepository.findById(id)
                .map(sourceMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Source not found with id: " + id));
    }

    public SourceDTO save(SourceDTO sourceDTO) {
        Source source = sourceMapper.toEntity(sourceDTO);
        source.setId(null); // Ensure creation
        return sourceMapper.toDto(sourceRepository.save(source));
    }

    public SourceDTO update(Long id, SourceDTO sourceDTO) {
        Source existingSource = sourceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Source not found with id: " + id));

        existingSource.setName(sourceDTO.getName());
        // Do not update requests set here

        return sourceMapper.toDto(sourceRepository.save(existingSource));
    }

    public void deleteById(Long id) {
        if (!sourceRepository.existsById(id)) {
            throw new RuntimeException("Source not found with id: " + id);
        }
        sourceRepository.deleteById(id);
    }
}
