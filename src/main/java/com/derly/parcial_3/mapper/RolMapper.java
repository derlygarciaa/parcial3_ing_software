package com.derly.parcial_3.mapper;

import com.derly.parcial_3.dto.request.RolRequestDto;
import com.derly.parcial_3.dto.response.RolResponseDto;
import com.derly.parcial_3.entity.Rol;

public class RolMapper {

    private RolMapper(){
    }

    public static Rol toEntity(RolRequestDto dto){
        if (dto == null) return null;

        Rol rol = new Rol();
        rol.setTipo(dto.tipo());
        return rol;
    }

    public static RolResponseDto toResponseDto(Rol rol){
        if (rol == null) return null;

        return new RolResponseDto(
                rol.getIdrol(),
                rol.getTipo()
        );
    }

    public static void updateEntity(Rol rol, RolRequestDto dto){
        if (rol == null || dto == null) return;

        rol.setTipo(dto.tipo());
    }
}
