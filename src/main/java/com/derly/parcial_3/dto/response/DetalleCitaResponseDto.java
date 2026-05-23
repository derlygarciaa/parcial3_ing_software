package com.derly.parcial_3.dto.response;

import java.time.LocalTime;

public record DetalleCitaResponseDto(

        Long iddetalle,
        LocalTime hora_inicio,
        LocalTime hora_fin,
        Double precio,
        Long idcita_fk, String infoCita,
        Long idopcion_fk, String nombreOpcionServ,
        Long idempleado_fk, String nombreEmpleado
) {
}
