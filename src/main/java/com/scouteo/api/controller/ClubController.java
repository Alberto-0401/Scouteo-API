package com.scouteo.api.controller;

import com.scouteo.api.dto.ClubDTO;
import com.scouteo.api.dto.ClubUpdateRequest;
import com.scouteo.api.service.ClubService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
@RequiredArgsConstructor
@PreAuthorize("hasRole('DIRECTIVA')")
public class ClubController {

    private final ClubService clubService;

    @GetMapping
    public ResponseEntity<List<ClubDTO>> findAll() {
        return ResponseEntity.ok(clubService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClubDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(clubService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClubDTO> update(@PathVariable Long id,
                                           @RequestBody ClubUpdateRequest request) {
        return ResponseEntity.ok(clubService.update(id, request));
    }
}