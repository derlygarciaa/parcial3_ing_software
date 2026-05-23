package com.derly.parcial_3.mapper;

import com.derly.parcial_3.dto.request.PagoRequestDto;
import com.derly.parcial_3.dto.response.PagoResponseDto;
import com.derly.parcial_3.entity.Pago;

public class PagoMapper {

    private PagoMapper(){
    }

    public static Pago toEntity(PagoRequestDto dto){
        if (dto == null) return null;

        Pago pago = new Pago();
        pago.setSubtotal(dto.subtotal());
        pago.setDescuento(dto.descuento());
        pago.setMetodo(dto.metodo());
        return pago;
    }

    public static PagoResponseDto toResponseDto(Pago pago){
        if (pago == null) return null;

        Double totalCita = pago.getSubtotal() - pago.getDescuento();

        return new PagoResponseDto(
                pago.getIdpago(),
                pago.getSubtotal(),
                pago.getDescuento(),
                totalCita, //resultado del calculo
                pago.getMetodo(),
                pago.getCitas().getIdcita(),
                "Pago de la cita # del cliente: " + pago.getCitas().getClientes().getNombres()
        );
    }

    public static void updateEntity(Pago pago, PagoRequestDto dto) {
        if (pago == null || dto == null) return;

        pago.setSubtotal(dto.subtotal());
        pago.setDescuento(dto.descuento());
        pago.setMetodo(dto.metodo());
    }
}
