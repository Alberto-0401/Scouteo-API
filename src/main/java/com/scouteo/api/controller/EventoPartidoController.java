package com.scouteo.api.controller;

import com.scouteo.api.dto.EventoPartidoDTO;
import com.scouteo.api.dto.EventoPartidoRequest;
import com.scouteo.api.service.EventoPartidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@RequiredArgsConstructor
public class EventoPartidoController {

    private final EventoPartidoService eventoService;

    @GetMapping("/partido/{partidoId}")
    public ResponseEntity<List<EventoPartidoDTO>> findByPartido(@PathVariable Long partidoId) {
        return ResponseEntity.ok(eventoService.findByPartido(partidoId));
    }

    @PostMapping
    public ResponseEntity<EventoPartidoDTO> create(@Valid @RequestBody EventoPartidoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventoService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventoPartidoDTO> update(@PathVariable Long id,
                                                    @RequestBody EventoPartidoRequest request) {
        return ResponseEntity.ok(eventoService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        eventoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}