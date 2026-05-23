package com.derly.parcial_3.service.impl;

import com.derly.parcial_3.dto.request.CitaRequestDto;
import com.derly.parcial_3.dto.response.CitaResponseDto;
import com.derly.parcial_3.entity.Cita;
import com.derly.parcial_3.entity.Cliente;
import com.derly.parcial_3.exception.RecursoNoEncontradoException;
import com.derly.parcial_3.mapper.CitaMapper;
import com.derly.parcial_3.repository.CitaRepository;
import com.derly.parcial_3.repository.ClienteRepository;
import com.derly.parcial_3.service.CitaService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaServiceImpl implements CitaService {

    private final CitaRepository citaRepository;
    private final ClienteRepository clienteRepository;

    public CitaServiceImpl(CitaRepository citaRepository, ClienteRepository clienteRepository){
        this.citaRepository = citaRepository;
        this.clienteRepository = clienteRepository;
    }

    @Override
    @Transactional
    public CitaResponseDto crear(CitaRequestDto dto){
        Cliente cliente = clienteRepository.findById(dto.idcliente_fk())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se puede programar la cita: El cliente con ID " + dto.idcliente_fk() + " no existe."
                ));

        Cita cita = CitaMapper.toEntity(dto);
        cita.setClientes(cliente); //asignar el cliente que esta en la cita
        Cita guardada = citaRepository.save(cita);
        return CitaMapper.toResponseDto(guardada);
    }

    @Override
    public List<CitaResponseDto> listar() {
        return citaRepository.findAll()
                .stream()
                .map(CitaMapper::toResponseDto)
                .toList();
    }

    @Override
    public CitaResponseDto buscarPorId(Long id) {
        return citaRepository.findById(id)
                .map(CitaMapper::toResponseDto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cita no encontrada con id: " + id
                ));
    }

    @Override
    @Transactional
    public CitaResponseDto actualizar(Long id, CitaRequestDto dto) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoría no encontrada con id: " + id
                ));

        // Si el ID del cliente cambió en el DTO, debemos buscar el nuevo cliente
        if (!cita.getClientes().getIdcliente().equals(dto.idcliente_fk())) {
            Cliente nuevoCliente = clienteRepository.findById(dto.idcliente_fk())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Nuevo cliente no encontrado con id: " + dto.idcliente_fk()
                    ));
            cita.setClientes(nuevoCliente);
        }

        CitaMapper.updateEntity(cita, dto);
        Cita actualizada = citaRepository.save(cita);

        return CitaMapper.toResponseDto(actualizada);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cita no encontrada con id: " + id
                ));
        citaRepository.delete(cita);
    }
}
