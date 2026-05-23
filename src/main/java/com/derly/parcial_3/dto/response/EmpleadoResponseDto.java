package com.derly.parcial_3.dto.response;

public record EmpleadoResponseDto(

        Long idempleado,
        String nombres,
        Boolean estado,
        Long idrol_fk, String nombreRol
) {
}
