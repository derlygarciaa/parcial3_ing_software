package com.derly.parcial_3.service;

import com.derly.parcial_3.dto.request.ZonaRequestDto;
import com.derly.parcial_3.dto.response.ZonaResponseDto;

import java.util.List;

public interface ZonaService {

    ZonaResponseDto crear(ZonaRequestDto dto);

    List<ZonaResponseDto> listar();

    ZonaResponseDto buscarPorId(Long id);

    ZonaResponseDto actualizar(Long id, ZonaRequestDto dto);

    void eliminar(Long id);
}
