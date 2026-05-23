package com.derly.parcial_3.dto.request;

import jakarta.validation.constraints.NotNull;
import com.derly.parcial_3.entity.Cita.estado_citas; //lo use para llamar el enum que uso para las cat

import java.time.LocalDate;
import java.time.LocalTime;

public record CitaRequestDto(

        @NotNull(message = "La fecha es obligatoria")
        LocalDate fecha,

        @NotNull(message = "La hora es obligatoria")
        LocalTime hora,

        @NotNull(message = "El estado de la cita es obligatoria")
        estado_citas estado,

        @NotNull(message = "El id del cliente es obligatorio")
        Long idcliente_fk
) {
}
