package com.derly.parcial_3.mapper;

import com.derly.parcial_3.dto.request.DetalleCitaRequestDto;
import com.derly.parcial_3.dto.response.DetalleCitaResponseDto;
import com.derly.parcial_3.entity.Detalle_cita;

public class DetalleCitaMapper {

    private DetalleCitaMapper(){
    }

    public static Detalle_cita toEntity(DetalleCitaRequestDto dto){
        Detalle_cita detalleCita = new Detalle_cita();
        detalleCita.setHora_inicio(dto.hora_inicio());
        detalleCita.setHora_fin(dto.hora_fin());
        detalleCita.setPrecio(dto.precio());
        return detalleCita;
    }

    public static DetalleCitaResponseDto toResponseDto(Detalle_cita detalleCita){
        return new DetalleCitaResponseDto(
                detalleCita.getIddetalle(),
                detalleCita.getHora_inicio(),
                detalleCita.getHora_fin(),
                detalleCita.getPrecio(),
                detalleCita.getCitas().getIdcita(),
                "Cita del cliente: " + detalleCita.getCitas().getClientes().getNombres(), //infocita
                detalleCita.getOpciones_servicio().getIdopciones(),
                detalleCita.getOpciones_servicio().getTipo().toString(),
                detalleCita.getEmpleados().getIdempleado(),
                detalleCita.getEmpleados().getNombres()
        );
    }

    public static void updateEntity(Detalle_cita detalleCita, DetalleCitaRequestDto dto){
        detalleCita.setHora_inicio(dto.hora_inicio());
        detalleCita.setHora_fin(dto.hora_fin());
        detalleCita.setPrecio(dto.precio());
    }
}
