package com.scouteo.api.controller;

import com.scouteo.api.dto.ConvocatoriaDTO;
import com.scouteo.api.dto.ConvocatoriaRequest;
import com.scouteo.api.service.ConvocatoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/convocatorias")
@RequiredArgsConstructor
public class ConvocatoriaController {

    private final ConvocatoriaService convocatoriaService;

    @GetMapping("/partido/{partidoId}")
    public ResponseEntity<List<ConvocatoriaDTO>> findByPartido(@PathVariable Long partidoId) {
        return ResponseEntity.ok(convocatoriaService.findByPartido(partidoId));
    }

    @PostMapping
    public ResponseEntity<ConvocatoriaDTO> create(@Valid @RequestBody ConvocatoriaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(convocatoriaService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConvocatoriaDTO> update(@PathVariable Long id,
                                                   @RequestBody ConvocatoriaRequest request) {
        return ResponseEntity.ok(convocatoriaService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        convocatoriaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}