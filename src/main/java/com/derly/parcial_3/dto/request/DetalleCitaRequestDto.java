package com.derly.parcial_3.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalTime;

public record DetalleCitaRequestDto(

        @NotNull(message = "La fecha es obligatoria")
        LocalTime hora_inicio,

        @NotNull(message = "La hora es obligatoria")
        LocalTime hora_fin,

        @NotNull(message = "El precio es obligatorio")
        @Positive(message = "El precio debe ser mayor que cero")
        Double precio,

        @NotNull(message = "El id de la cita es obligatorio")
        Long idcita_fk,

        @NotNull(message = "El id de la opcion del servicio es obligatorio")
        Long idopcion_fk,

        @NotNull(message = "El id del empleado es obligatorio")
        Long idempleado_fk
) {
}
