package com.derly.parcial_3.service;

import com.derly.parcial_3.dto.request.PagoRequestDto;
import com.derly.parcial_3.dto.response.PagoResponseDto;

import java.util.List;

public interface PagoService {

    PagoResponseDto crear(PagoRequestDto dto);

    List<PagoResponseDto> listar();

    PagoResponseDto buscarPorId(Long id);

    PagoResponseDto actualizar(Long id, PagoRequestDto dto);

    void eliminar(Long id);
}
