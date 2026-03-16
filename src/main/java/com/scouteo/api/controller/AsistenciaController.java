package com.scouteo.api.controller;

import com.scouteo.api.dto.AsistenciaDTO;
import com.scouteo.api.dto.AsistenciaRequest;
import com.scouteo.api.service.AsistenciaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
@RequiredArgsConstructor
public class AsistenciaController {

    private final AsistenciaService asistenciaService;

    @GetMapping("/entrenamiento/{id}")
    public ResponseEntity<List<AsistenciaDTO>> findByEntrenamiento(@PathVariable Long id) {
        return ResponseEntity.ok(asistenciaService.findByEntrenamiento(id));
    }

    @PostMapping
    public ResponseEntity<AsistenciaDTO> create(@Valid @RequestBody AsistenciaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(asistenciaService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AsistenciaDTO> update(@PathVariable Long id,
                                                 @RequestBody AsistenciaRequest request) {
        return ResponseEntity.ok(asistenciaService.update(id, request));
    }
}