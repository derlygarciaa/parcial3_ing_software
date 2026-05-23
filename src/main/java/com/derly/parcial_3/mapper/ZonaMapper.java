package com.derly.parcial_3.mapper;

import com.derly.parcial_3.dto.request.ZonaRequestDto;
import com.derly.parcial_3.dto.response.ZonaResponseDto;
import com.derly.parcial_3.entity.Zona;

public class ZonaMapper {

    private ZonaMapper(){
    }

    public static Zona toEntity(ZonaRequestDto dto){
        if (dto == null) return null;

        Zona zona = new Zona();
        zona.setTipo(dto.tipo());
        return zona;
    }

    public static ZonaResponseDto toResponseDto(Zona zona){
        if (zona == null) return null;

        return new ZonaResponseDto(
                zona.getIdzona(),
                zona.getTipo()
        );
    }

    public static void updateEntity(Zona zona, ZonaRequestDto dto){
        if (zona == null || dto == null) return;

        zona.setTipo(dto.tipo());
    }
}
