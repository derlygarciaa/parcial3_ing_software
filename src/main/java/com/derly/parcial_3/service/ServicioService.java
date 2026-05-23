package com.derly.parcial_3.service;

import com.derly.parcial_3.dto.request.ServicioRequestDto;
import com.derly.parcial_3.dto.response.ServicioResponseDto;

import java.util.List;

public interface ServicioService {

    ServicioResponseDto crear(ServicioRequestDto dto);

    List<ServicioResponseDto> listar();

    ServicioResponseDto buscarPorId(Long id);

    ServicioResponseDto actualizar(Long id, ServicioRequestDto dto);

    void eliminar(Long id);
}
