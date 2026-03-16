package com.scouteo.api.controller;

import com.scouteo.api.dto.RankingEntryDTO;
import com.scouteo.api.service.RankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ranking")
@RequiredArgsConstructor
public class RankingController {

    private final RankingService rankingService;

    @GetMapping("/goleadores")
    public ResponseEntity<List<RankingEntryDTO>> topGoleadores(
            @RequestParam(required = false) Long equipoId,
            @RequestParam(required = false) String temporada) {
        return ResponseEntity.ok(rankingService.topGoleadores(equipoId, temporada));
    }

    @GetMapping("/asistencias")
    public ResponseEntity<List<RankingEntryDTO>> topAsistencias(
            @RequestParam(required = false) Long equipoId,
            @RequestParam(required = false) String temporada) {
        return ResponseEntity.ok(rankingService.topAsistencias(equipoId, temporada));
    }

    @GetMapping("/valoracion")
    public ResponseEntity<List<RankingEntryDTO>> topValoracion(
            @RequestParam(required = false) Long equipoId,
            @RequestParam(required = false) String temporada) {
        return ResponseEntity.ok(rankingService.topValoracion(equipoId, temporada));
    }
}