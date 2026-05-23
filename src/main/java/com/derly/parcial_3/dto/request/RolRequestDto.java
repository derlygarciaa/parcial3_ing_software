package com.derly.parcial_3.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RolRequestDto(

        @NotBlank(message = "El tipo de rol es obligatorio")
        String tipo
) {
}
