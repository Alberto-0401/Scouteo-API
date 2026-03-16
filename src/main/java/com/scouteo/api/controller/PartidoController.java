package com.scouteo.api.controller;

import com.scouteo.api.dto.PartidoCreateRequest;
import com.scouteo.api.dto.PartidoDTO;
import com.scouteo.api.service.PartidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partidos")
@RequiredArgsConstructor
public class PartidoController {

    private final PartidoService partidoService;

    @GetMapping
    public ResponseEntity<List<PartidoDTO>> findAll(
            @RequestParam(required = false) Long equipoId,
            @RequestParam(required = false) String temporada) {
        return ResponseEntity.ok(partidoService.findAll(equipoId, temporada));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartidoDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(partidoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PartidoDTO> create(@Valid @RequestBody PartidoCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(partidoService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PartidoDTO> update(@PathVariable Long id,
                                              @RequestBody PartidoCreateRequest request) {
        return ResponseEntity.ok(partidoService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        partidoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}