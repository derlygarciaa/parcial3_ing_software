package com.derly.parcial_3.service;

import com.derly.parcial_3.dto.request.DetalleCitaRequestDto;
import com.derly.parcial_3.dto.response.DetalleCitaResponseDto;

import java.util.List;

public interface DetalleCitaService {

    DetalleCitaResponseDto crear(DetalleCitaRequestDto dto);

    List<DetalleCitaResponseDto> listar();

    DetalleCitaResponseDto buscarPorId(Long id);

    DetalleCitaResponseDto actualizar(Long id, DetalleCitaRequestDto dto);

    void eliminar(Long id);
}
