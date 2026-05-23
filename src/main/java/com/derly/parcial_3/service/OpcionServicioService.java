package com.derly.parcial_3.service;

import com.derly.parcial_3.dto.request.OpcionServicioRequestDto;
import com.derly.parcial_3.dto.response.OpcionServicioResponseDto;

import java.util.List;

public interface OpcionServicioService {

    OpcionServicioResponseDto crear(OpcionServicioRequestDto dto);

    List<OpcionServicioResponseDto> listar();

    OpcionServicioResponseDto buscarPorId(Long id);

    OpcionServicioResponseDto actualizar(Long id, OpcionServicioRequestDto dto);

    void eliminar(Long id);
}
