package com.derly.parcial_3.service.impl;

import com.derly.parcial_3.dto.request.OpcionServicioRequestDto;
import com.derly.parcial_3.dto.response.OpcionServicioResponseDto;
import com.derly.parcial_3.entity.Opcion_servicio;
import com.derly.parcial_3.entity.Servicio;
import com.derly.parcial_3.exception.RecursoNoEncontradoException;
import com.derly.parcial_3.mapper.OpcionServicioMapper;
import com.derly.parcial_3.repository.OpcionServicioRepository;
import com.derly.parcial_3.repository.ServicioRepository;
import com.derly.parcial_3.service.OpcionServicioService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OpcionServicioServiceImpl implements OpcionServicioService {

    private final OpcionServicioRepository opcionServicioRepository;
    private final ServicioRepository servicioRepository;

    public OpcionServicioServiceImpl(OpcionServicioRepository opcionServicioRepository,
                                     ServicioRepository servicioRepository){
        this.opcionServicioRepository = opcionServicioRepository;
        this.servicioRepository = servicioRepository;
    }

    @Override
    @Transactional
    public OpcionServicioResponseDto crear(OpcionServicioRequestDto dto) {
        Servicio servicio = servicioRepository.findById(dto.idservicio_fk())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Servicio no encontrado con id: " + dto.idservicio_fk()
                ));

        Opcion_servicio opcionServicio = OpcionServicioMapper.toEntity(dto);
        opcionServicio.setServicios(servicio);
        Opcion_servicio guardado = opcionServicioRepository.save(opcionServicio);
        return OpcionServicioMapper.toResponseDto(guardado);
    }

    @Override
    public List<OpcionServicioResponseDto> listar() {
        return opcionServicioRepository.findAll()
                .stream()
                .map(OpcionServicioMapper::toResponseDto)
                .toList();
    }

    @Override
    public OpcionServicioResponseDto buscarPorId(Long id) {
        return opcionServicioRepository.findById(id)
                .map(OpcionServicioMapper::toResponseDto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Opción de servicio no encontrada con id: " + id
                ));
    }

    @Override
    @Transactional
    public OpcionServicioResponseDto actualizar(Long id, OpcionServicioRequestDto dto) {
        Opcion_servicio opcionServicio = opcionServicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Opción no encontrada con id: " + id
                ));

        if (!opcionServicio.getServicios().getIdservicio().equals(dto.idservicio_fk())) {
            Servicio nuevoServicio = servicioRepository.findById(dto.idservicio_fk())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Nuevo servicio no encontrado con id: " + dto.idservicio_fk()
                    ));
            opcionServicio.setServicios(nuevoServicio);
        }

        OpcionServicioMapper.updateEntity(opcionServicio, dto);
        Opcion_servicio actualizada = opcionServicioRepository.save(opcionServicio);

        return OpcionServicioMapper.toResponseDto(actualizada);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Opcion_servicio opcionServicio = opcionServicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Opción no encontrada con id: " + id
                ));
        opcionServicioRepository.delete(opcionServicio);
    }
}
