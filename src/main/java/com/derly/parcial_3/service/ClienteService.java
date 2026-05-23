package com.derly.parcial_3.service;

import com.derly.parcial_3.dto.request.ClienteRequestDto;
import com.derly.parcial_3.dto.response.ClienteResponseDto;

import java.util.List;

public interface ClienteService {

    ClienteResponseDto crear(ClienteRequestDto dto);

    List<ClienteResponseDto> listar();

    ClienteResponseDto buscarPorId(Long id);

    ClienteResponseDto actualizar(Long id, ClienteRequestDto dto);

    void eliminar(Long id);
}
