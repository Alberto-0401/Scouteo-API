package com.scouteo.api.controller;

import com.scouteo.api.dto.HistorialMedicoDTO;
import com.scouteo.api.dto.HistorialMedicoRequest;
import com.scouteo.api.service.HistorialMedicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historial-medico")
@RequiredArgsConstructor
public class HistorialMedicoController {

    private final HistorialMedicoService historialMedicoService;

    @GetMapping("/jugador/{jugadorId}")
    public ResponseEntity<List<HistorialMedicoDTO>> findByJugador(@PathVariable Long jugadorId) {
        return ResponseEntity.ok(historialMedicoService.findByJugador(jugadorId));
    }

    @PostMapping
    public ResponseEntity<HistorialMedicoDTO> create(@Valid @RequestBody HistorialMedicoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(historialMedicoService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistorialMedicoDTO> update(@PathVariable Long id,
                                                      @RequestBody HistorialMedicoRequest request) {
        return ResponseEntity.ok(historialMedicoService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        historialMedicoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}