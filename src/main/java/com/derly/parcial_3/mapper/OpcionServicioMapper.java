package com.derly.parcial_3.mapper;

import com.derly.parcial_3.dto.request.OpcionServicioRequestDto;
import com.derly.parcial_3.dto.response.OpcionServicioResponseDto;
import com.derly.parcial_3.entity.Opcion_servicio;

public class OpcionServicioMapper {

    private OpcionServicioMapper(){
    }

    public static Opcion_servicio toEntity(OpcionServicioRequestDto dto){
        if (dto == null) return null;

        Opcion_servicio opcionServicio = new Opcion_servicio();
        opcionServicio.setTipo(dto.tipo());
        opcionServicio.setDuracion(dto.duracion());
        opcionServicio.setPrecio(dto.precio());
        return opcionServicio;
    }

    public static OpcionServicioResponseDto toResponseDto(Opcion_servicio opcionServicio){
        if (opcionServicio == null) return null;

        return new OpcionServicioResponseDto(
                opcionServicio.getIdopciones(),
                opcionServicio.getTipo(),
                opcionServicio.getDuracion(),
                opcionServicio.getPrecio(),
                opcionServicio.getServicios().getIdservicio(),
                opcionServicio.getServicios().getTipo().toString() //nombreServicio
        );
    }

    public static void updateEntity(Opcion_servicio opcionServicio, OpcionServicioRequestDto dto){
        if (opcionServicio == null || dto == null) return;

        opcionServicio.setTipo(dto.tipo());
        opcionServicio.setDuracion(dto.duracion());
        opcionServicio.setPrecio(dto.precio());
    }
}
