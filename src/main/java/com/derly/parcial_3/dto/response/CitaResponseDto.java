package com.derly.parcial_3.dto.response;

import com.derly.parcial_3.entity.Cita.estado_citas;

import java.time.LocalDate;
import java.time.LocalTime;

public record CitaResponseDto(

        Long idcita,
        LocalDate fecha,
        LocalTime hora,
        estado_citas estado,
        Long idcliente_fk, String nombreCliente
        //su uso del string es para ver el dato del cliente y no el id de ese cliente
) {
}
