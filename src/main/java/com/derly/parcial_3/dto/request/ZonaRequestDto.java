package com.derly.parcial_3.dto.request;

import com.derly.parcial_3.entity.Zona.tipo_zn;
import jakarta.validation.constraints.NotNull;

public record ZonaRequestDto(

        @NotNull(message = "El tipo de categoría es obligatorio, elije uñas o cejas")
        tipo_zn tipo
) {
}

