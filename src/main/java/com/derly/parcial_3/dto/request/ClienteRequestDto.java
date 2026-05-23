package com.derly.parcial_3.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ClienteRequestDto(

        @NotBlank(message = "El nombre es obligatorio")
        String nombres,

        @NotBlank(message = "El número de telefono es obligatorio")
        @Size(min = 8, max = 15, message = "El número de telefono debe ser max 15")
        String telefono,

        @NotNull(message = "El estado del cliente es obligatorio")
        Boolean estado
) {
}
