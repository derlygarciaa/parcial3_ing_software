package com.derly.parcial_3.dto.response;

import com.derly.parcial_3.entity.Pago.metodo_pago;

public record PagoResponseDto(

        Long idpago,
        Double subtotal,
        Double descuento,
        Double total, //es para que el usuario vea la respuesta del total de la cita
        metodo_pago metodo,
        Long idcita_fk, String infoCita
) {
}
