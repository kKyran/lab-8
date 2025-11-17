package com.example.lab_8.controller;
import com.example.lab_8.dto.SourceDTO;
import com.example.lab_8.service.SourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sources")
public class SourceController {

    @Autowired
    private SourceService sourceService;

    @GetMapping
    public ResponseEntity<List<SourceDTO>> getAllSources() {
        return ResponseEntity.ok(sourceService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SourceDTO> getSourceById(@PathVariable Long id) {
        return ResponseEntity.ok(sourceService.findById(id));
    }

    @PostMapping
    public ResponseEntity<SourceDTO> createSource(@RequestBody SourceDTO sourceDTO) {
        SourceDTO createdSource = sourceService.save(sourceDTO);
        return new ResponseEntity<>(createdSource, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SourceDTO> updateSource(@PathVariable Long id, @RequestBody SourceDTO sourceDTO) {
        return ResponseEntity.ok(sourceService.update(id, sourceDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSource(@PathVariable Long id) {
        sourceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
