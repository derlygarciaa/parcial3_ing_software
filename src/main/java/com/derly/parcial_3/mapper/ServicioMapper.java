package com.derly.parcial_3.mapper;

import com.derly.parcial_3.dto.request.ServicioRequestDto;
import com.derly.parcial_3.dto.response.ServicioResponseDto;
import com.derly.parcial_3.entity.Servicio;

public class ServicioMapper {

    private ServicioMapper(){
    }

    public static Servicio toEntity(ServicioRequestDto dto){
        if (dto == null) return null;

        Servicio servicio = new Servicio();
        servicio.setTipo(dto.tipo());
        return servicio;
    }

    public static ServicioResponseDto toResponseDto(Servicio servicio){
        if (servicio == null) return null;

        return new ServicioResponseDto(
                servicio.getIdservicio(),
                servicio.getTipo(),
                servicio.getCategorias().getIdcategoria(),
                servicio.getCategorias().getTipo().toString() //nombreCategoria
        );
    }

    public static void updateEntity(Servicio servicio, ServicioRequestDto dto){
        if (servicio == null || dto == null) return;

        servicio.setTipo(dto.tipo());
    }
}
