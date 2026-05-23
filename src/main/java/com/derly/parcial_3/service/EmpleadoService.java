package com.derly.parcial_3.service;

import com.derly.parcial_3.dto.request.EmpleadoRequestDto;
import com.derly.parcial_3.dto.response.EmpleadoResponseDto;

import java.util.List;

public interface EmpleadoService {

    EmpleadoResponseDto crear(EmpleadoRequestDto dto);

    List<EmpleadoResponseDto> listar();

    EmpleadoResponseDto buscarPorId(Long id);

    EmpleadoResponseDto actualizar(Long id, EmpleadoRequestDto dto);

    void eliminar(Long id);
}
