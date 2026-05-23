package com.derly.parcial_3.dto.request;

import com.derly.parcial_3.entity.Opcion_servicio.tipo_opc; //lo use para llamar el enum que uso para las opc de serv
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalTime;

public record OpcionServicioRequestDto(

        @NotNull(message = "La opcion del servicio es obligatoria")
        tipo_opc tipo,

        @NotNull(message = "La duracion es obligatoria")
        LocalTime duracion,

        @NotNull(message = "El precio es obligatorio")
        @Positive(message = "El precio debe ser mayor que cero")
        Double precio,

        @NotNull(message = "El id del servicio es obligatorio")
        Long idservicio_fk
) {
}
