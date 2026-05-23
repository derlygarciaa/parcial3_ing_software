package com.derly.parcial_3.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import com.derly.parcial_3.entity.Pago.metodo_pago; //lo use para llamar el enum que uso para los metodos pago

public record PagoRequestDto(

        @NotNull(message = "El subtotal es obligatorio")
        @Positive(message = "El subtotal debe ser mayor que cero")
        Double subtotal,

        @NotNull(message ="El descuento es obligatorio, si no hay descuento ponga 0")
        @PositiveOrZero(message = "El descuento debe ser igual o mayor que cero")
        Double descuento,

        @NotNull(message = "El metodo de pago es obligatorio")
        metodo_pago metodo,

        @NotNull(message = "El id de la cita es obligatorio")
        Long idcita_fk
) {
}
