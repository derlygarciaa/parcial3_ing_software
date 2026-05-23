package com.derly.parcial_3.mapper;

import com.derly.parcial_3.dto.request.EmpleadoRequestDto;
import com.derly.parcial_3.dto.response.EmpleadoResponseDto;
import com.derly.parcial_3.entity.Empleado;

public class EmpleadoMapper {

    private EmpleadoMapper(){
    }

    public static Empleado toEntity(EmpleadoRequestDto dto){
        if (dto == null) return null;

        Empleado empleado = new Empleado();
        empleado.setNombres(dto.nombres());
        empleado.setUsername(dto.username());
        empleado.setTelefono(dto.telefono());
        empleado.setContraseña(dto.contraseña());
        empleado.setEstado(dto.estado());
        return empleado;
    }

    public static EmpleadoResponseDto toResponseDto(Empleado empleado){
        if (empleado == null) return null;

        return new EmpleadoResponseDto(
                empleado.getIdempleado(),
                empleado.getNombres(),
                empleado.getEstado(),
                empleado.getRoles().getIdrol(),
                empleado.getRoles().getTipo() //nombreRol
        );
    }

    public static void updateEntity(Empleado empleado, EmpleadoRequestDto dto){
        if (empleado == null || dto == null) return;

        empleado.setNombres(dto.nombres());
        empleado.setUsername(dto.username());
        empleado.setTelefono(dto.telefono());
        empleado.setEstado(dto.estado());
    }
}
