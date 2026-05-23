package com.derly.parcial_3.mapper;

import com.derly.parcial_3.dto.request.ClienteRequestDto;
import com.derly.parcial_3.dto.response.ClienteResponseDto;
import com.derly.parcial_3.entity.Cliente;

public class ClienteMapper {

    private ClienteMapper(){
    }

    public static Cliente toEntity(ClienteRequestDto dto){
        Cliente cliente = new Cliente();
        cliente.setNombres(dto.nombres());
        cliente.setTelefono(dto.telefono());
        cliente.setEstado(dto.estado());
        return cliente;
    }

    public static ClienteResponseDto toResponseDto(Cliente cliente){
        return new ClienteResponseDto(
                cliente.getIdcliente(),
                cliente.getNombres(),
                cliente.getEstado()
        );
    }

    public static void updateEntity(Cliente cliente, ClienteRequestDto dto){
        cliente.setNombres(dto.nombres());
        cliente.setTelefono(dto.telefono());
        cliente.setEstado(dto.estado());
    }
}
