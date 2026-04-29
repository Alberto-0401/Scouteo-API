package com.scouteo.api.controller;

import com.scouteo.api.dto.EquipoDTO;
import com.scouteo.api.dto.EquipoRequest;
import com.scouteo.api.dto.UsuarioDTO;
import com.scouteo.api.service.EquipoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
@RequiredArgsConstructor
public class EquipoController {

    private final EquipoService equipoService;

    @GetMapping
    public ResponseEntity<List<EquipoDTO>> findAll() {
        return ResponseEntity.ok(equipoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipoDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(equipoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<EquipoDTO> create(@Valid @RequestBody EquipoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(equipoService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipoDTO> update(@PathVariable Long id,
                                             @RequestBody EquipoRequest request) {
        return ResponseEntity.ok(equipoService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        equipoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/entrenadores")
    public ResponseEntity<List<UsuarioDTO>> getEntrenadores(@PathVariable Long id) {
        return ResponseEntity.ok(equipoService.getEntrenadores(id));
    }

    @PostMapping("/{id}/entrenadores/{usuarioId}")
    public ResponseEntity<Void> asignarEntrenador(@PathVariable Long id, @PathVariable Long usuarioId) {
        equipoService.asignarEntrenador(id, usuarioId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/entrenadores/{usuarioId}")
    public ResponseEntity<Void> quitarEntrenador(@PathVariable Long id, @PathVariable Long usuarioId) {
        equipoService.quitarEntrenador(id, usuarioId);
        return ResponseEntity.noContent().build();
    }
}