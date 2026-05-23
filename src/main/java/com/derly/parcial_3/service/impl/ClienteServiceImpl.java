package com.derly.parcial_3.service.impl;

import com.derly.parcial_3.dto.request.ClienteRequestDto;
import com.derly.parcial_3.dto.response.ClienteResponseDto;
import com.derly.parcial_3.entity.Cliente;
import com.derly.parcial_3.exception.RecursoNoEncontradoException;
import com.derly.parcial_3.mapper.ClienteMapper;
import com.derly.parcial_3.repository.ClienteRepository;
import com.derly.parcial_3.service.ClienteService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    @Override
    @Transactional
    public ClienteResponseDto crear(ClienteRequestDto dto){
        Cliente cliente = ClienteMapper.toEntity(dto);
        Cliente guardado = clienteRepository.save(cliente);
        return ClienteMapper.toResponseDto(guardado);
    }

    @Override
    public List<ClienteResponseDto> listar() {
        return clienteRepository.findAll()
                .stream()
                .map(ClienteMapper::toResponseDto)
                .toList();
    }

    @Override
    public ClienteResponseDto buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .map(ClienteMapper::toResponseDto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cliente no encontrado con id: " + id
                ));
    }

    @Override
    @Transactional
    public ClienteResponseDto actualizar(Long id, ClienteRequestDto dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cliente no encontrado con id: " + id
                ));

        ClienteMapper.updateEntity(cliente, dto);
        Cliente actualizado = clienteRepository.save(cliente);

        return ClienteMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cliente no encontrado con id: " + id
                ));
        clienteRepository.delete(cliente);
    }
}
