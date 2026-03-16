package com.scouteo.api.controller;

import com.scouteo.api.dto.ObjetivoDTO;
import com.scouteo.api.dto.ObjetivoRequest;
import com.scouteo.api.service.ObjetivoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/objetivos")
@RequiredArgsConstructor
public class ObjetivoController {

    private final ObjetivoService objetivoService;

    @GetMapping
    public ResponseEntity<List<ObjetivoDTO>> findAll() {
        return ResponseEntity.ok(objetivoService.findAll());
    }

    @PostMapping
    public ResponseEntity<ObjetivoDTO> create(@Valid @RequestBody ObjetivoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(objetivoService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ObjetivoDTO> update(@PathVariable Long id,
                                               @RequestBody ObjetivoRequest request) {
        return ResponseEntity.ok(objetivoService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        objetivoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}