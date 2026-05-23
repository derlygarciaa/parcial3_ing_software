package com.derly.parcial_3.service;

import com.derly.parcial_3.dto.request.RolRequestDto;
import com.derly.parcial_3.dto.response.RolResponseDto;

import java.util.List;

public interface RolService {

    RolResponseDto crear(RolRequestDto dto);

    List<RolResponseDto> listar();

    RolResponseDto buscarPorId(Long id);

    RolResponseDto actualizar(Long id, RolRequestDto dto);

    void eliminar(Long id);
}
