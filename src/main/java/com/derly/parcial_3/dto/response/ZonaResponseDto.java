package com.derly.parcial_3.dto.response;

import com.derly.parcial_3.entity.Zona.tipo_zn;

public record ZonaResponseDto(

        Long idzona,
        tipo_zn tipo
) {
}
