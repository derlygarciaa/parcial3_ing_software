package com.derly.parcial_3.service;

import com.derly.parcial_3.dto.request.CitaRequestDto;
import com.derly.parcial_3.dto.response.CitaResponseDto;

import java.util.List;

public interface CitaService {

    CitaResponseDto crear(CitaRequestDto dto);

    List<CitaResponseDto> listar();

    CitaResponseDto buscarPorId(Long id);

    CitaResponseDto actualizar(Long id, CitaRequestDto dto);

    void eliminar(Long id);
}
