package com.derly.parcial_3.mapper;

import com.derly.parcial_3.dto.response.CitaResponseDto;
import com.derly.parcial_3.dto.request.CitaRequestDto;
import com.derly.parcial_3.entity.Cita;

public class CitaMapper {

    private CitaMapper(){
    }

    public static Cita toEntity(CitaRequestDto dto){
        if (dto == null) return null;

        Cita cita = new Cita();
        cita.setFecha(dto.fecha());
        cita.setHora(dto.hora());
        cita.setEstado(dto.estado());
        return cita;
    }

    public static CitaResponseDto toResponseDto(Cita cita){
        if (cita == null) return null;

        return new CitaResponseDto(
                cita.getIdcita(),
                cita.getFecha(),
                cita.getHora(),
                cita.getEstado(),
                cita.getClientes().getIdcliente(),
                cita.getClientes().getNombres()
        );
    }

    public static void updateEntity(Cita cita, CitaRequestDto dto){
        if (cita == null || dto == null) return;

        cita.setFecha(dto.fecha());
        cita.setHora(dto.hora());
        cita.setEstado(dto.estado());
    }
}
