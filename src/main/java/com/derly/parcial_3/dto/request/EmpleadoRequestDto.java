package com.derly.parcial_3.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EmpleadoRequestDto(

        @NotBlank(message = "El nombre es obligatorio")
        String nombres,

        @NotBlank(message = "El username es obligatorio")
        String username,

        @NotBlank(message = "El número de telefono es obligatorio")
        @Size(min = 8, max = 15, message = "El número de telefono debe ser max 15")
        String telefono,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 8, max = 100, message = "La contraseña debe tener min 8 caracteres")
        String contraseña,

        @NotNull(message = "El estado del empleado es obligatorio")
        Boolean estado,

        @NotNull(message = "El id del rol es obligatorio")
        Long idrol_fk
) {
}
