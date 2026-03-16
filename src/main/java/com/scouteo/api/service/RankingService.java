package com.scouteo.api.service;

import com.scouteo.api.dto.RankingEntryDTO;
import com.scouteo.api.repository.RankingRepository;
import com.scouteo.api.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RankingService {

    private final RankingRepository rankingRepository;
    private final SecurityUtils securityUtils;

    @Transactional(readOnly = true)
    public List<RankingEntryDTO> topGoleadores(Long equipoId, String temporada) {
        Long clubId = securityUtils.getCurrentClubId();
        return rankingRepository.topGoleadores(clubId, equipoId, temporada);
    }

    @Transactional(readOnly = true)
    public List<RankingEntryDTO> topAsistencias(Long equipoId, String temporada) {
        Long clubId = securityUtils.getCurrentClubId();
        return rankingRepository.topAsistencias(clubId, equipoId, temporada);
    }

    @Transactional(readOnly = true)
    public List<RankingEntryDTO> topValoracion(Long equipoId, String temporada) {
        Long clubId = securityUtils.getCurrentClubId();
        return rankingRepository.topValoracion(clubId, equipoId, temporada);
    }
}