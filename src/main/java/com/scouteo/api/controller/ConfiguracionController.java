package com.scouteo.api.controller;

import com.scouteo.api.dto.ConfiguracionDTO;
import com.scouteo.api.dto.ConfiguracionUpdateRequest;
import com.scouteo.api.service.ConfiguracionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/configuracion")
@RequiredArgsConstructor
public class ConfiguracionController {

    private final ConfiguracionService configuracionService;

    @GetMapping
    public ResponseEntity<ConfiguracionDTO> getConfiguracion() {
        return ResponseEntity.ok(configuracionService.findByClub());
    }

    @PutMapping
    @PreAuthorize("hasRole('DIRECTIVA')")
    public ResponseEntity<ConfiguracionDTO> update(@RequestBody ConfiguracionUpdateRequest request) {
        return ResponseEntity.ok(configuracionService.update(request));
    }
}