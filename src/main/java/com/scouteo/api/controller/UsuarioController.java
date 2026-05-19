package com.scouteo.api.controller;

import com.scouteo.api.dto.UsuarioCreateRequest;
import com.scouteo.api.dto.UsuarioDTO;
import com.scouteo.api.dto.UsuarioUpdateRequest;
import com.scouteo.api.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> findAll(
            @RequestParam(required = false) String rol) {
        return ResponseEntity.ok(usuarioService.findAll(rol));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('DIRECTIVA') or hasRole('ENTRENADOR')")
    public ResponseEntity<UsuarioDTO> create(@Valid @RequestBody UsuarioCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> update(@PathVariable Long id,
                                              @RequestBody UsuarioUpdateRequest request) {
        return ResponseEntity.ok(usuarioService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('DIRECTIVA')")
    public ResponseEntity<Map<String, Boolean>> delete(@PathVariable Long id) {
        boolean clubDesactivado = usuarioService.delete(id);
        return ResponseEntity.ok(Map.of("clubDesactivado", clubDesactivado));
    }
}