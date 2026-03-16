package com.scouteo.api.controller;

import com.scouteo.api.dto.EntrenamientoDTO;
import com.scouteo.api.dto.EntrenamientoRequest;
import com.scouteo.api.service.EntrenamientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenamientos")
@RequiredArgsConstructor
public class EntrenamientoController {

    private final EntrenamientoService entrenamientoService;

    @GetMapping
    public ResponseEntity<List<EntrenamientoDTO>> findAll(
            @RequestParam(required = false) Long equipoId) {
        return ResponseEntity.ok(entrenamientoService.findAll(equipoId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntrenamientoDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(entrenamientoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<EntrenamientoDTO> create(@Valid @RequestBody EntrenamientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(entrenamientoService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntrenamientoDTO> update(@PathVariable Long id,
                                                    @RequestBody EntrenamientoRequest request) {
        return ResponseEntity.ok(entrenamientoService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        entrenamientoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}