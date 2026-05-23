package com.derly.parcial_3.dto.request;

import com.derly.parcial_3.entity.Servicio.tipo_serv;
import jakarta.validation.constraints.NotNull;

public record ServicioRequestDto(

        @NotNull(message = "El tipo de servicio es obligatorio")
        tipo_serv tipo,

        @NotNull(message = "El id de la categoria es obligatorio")
        Long idcategoria_fk
) {
}
