package com.scouteo.api.dto;

import com.scouteo.api.entity.enums.MotivoBaja;
import com.scouteo.api.entity.enums.TipoConvocatoria;
import jakarta.validation.constraints.NotNull;

public record ConvocatoriaRequest(
        @NotNull Long partidoId,
        @NotNull Long jugadorId,
        @NotNull TipoConvocatoria tipo,
        MotivoBaja motivoBaja
) {}