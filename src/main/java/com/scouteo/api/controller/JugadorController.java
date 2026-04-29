package com.scouteo.api.controller;

import com.scouteo.api.dto.JugadorCreateRequest;
import com.scouteo.api.dto.JugadorDTO;
import com.scouteo.api.dto.JugadorEstadisticasDTO;
import com.scouteo.api.dto.JugadorUpdateRequest;
import com.scouteo.api.repository.JugadorRepository;
import com.scouteo.api.service.JugadorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
@RequiredArgsConstructor
public class JugadorController {

    private final JugadorService jugadorService;
    private final JugadorRepository jugadorRepository;

    @GetMapping
    public ResponseEntity<List<JugadorDTO>> findAll(
            @RequestParam(required = false) Long equipoId) {
        return ResponseEntity.ok(jugadorService.findAll(equipoId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JugadorDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(jugadorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<JugadorDTO> create(@Valid @RequestBody JugadorCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jugadorService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JugadorDTO> update(@PathVariable Long id,
                                              @RequestBody JugadorUpdateRequest request) {
        return ResponseEntity.ok(jugadorService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        jugadorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/estadisticas")
    public ResponseEntity<JugadorEstadisticasDTO> getEstadisticas(@PathVariable Long id) {
        return jugadorRepository.findEstadisticasByJugadorId(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}