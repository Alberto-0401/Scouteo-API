package com.scouteo.api.controller;

import com.scouteo.api.dto.AlineacionCreateRequest;
import com.scouteo.api.dto.AlineacionDTO;
import com.scouteo.api.service.AlineacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alineaciones")
@RequiredArgsConstructor
public class AlineacionController {

    private final AlineacionService alineacionService;

    @GetMapping("/partido/{partidoId}")
    public ResponseEntity<List<AlineacionDTO>> findByPartido(@PathVariable Long partidoId) {
        return ResponseEntity.ok(alineacionService.findByPartido(partidoId));
    }

    @PostMapping
    public ResponseEntity<AlineacionDTO> create(@Valid @RequestBody AlineacionCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alineacionService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlineacionDTO> update(@PathVariable Long id,
                                                 @RequestBody AlineacionCreateRequest request) {
        return ResponseEntity.ok(alineacionService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        alineacionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}