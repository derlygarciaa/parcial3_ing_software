package com.derly.parcial_3.dto.response;

import com.derly.parcial_3.entity.Opcion_servicio.tipo_opc;

import java.time.LocalTime;

public record OpcionServicioResponseDto(

        Long idopciones,
        tipo_opc tipo,
        LocalTime duracion,
        Double precio,
        Long idservicio_fk, String nombreServicio
) {
}
