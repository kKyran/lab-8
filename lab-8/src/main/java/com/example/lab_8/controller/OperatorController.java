package com.example.lab_8.controller;
import com.example.lab_8.dto.OperatorDTO;
import com.example.lab_8.service.OperatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/operators")
public class OperatorController {

    @Autowired
    private OperatorService operatorService;

    @GetMapping
    public ResponseEntity<List<OperatorDTO>> getAllOperators() {
        return ResponseEntity.ok(operatorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OperatorDTO> getOperatorById(@PathVariable Long id) {
        return ResponseEntity.ok(operatorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<OperatorDTO> createOperator(@RequestBody OperatorDTO operatorDTO) {
        OperatorDTO createdOperator = operatorService.save(operatorDTO);
        return new ResponseEntity<>(createdOperator, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OperatorDTO> updateOperator(@PathVariable Long id, @RequestBody OperatorDTO operatorDTO) {
        return ResponseEntity.ok(operatorService.update(id, operatorDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOperator(@PathVariable Long id) {
        operatorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
