package com.derly.parcial_3.service.impl;

import com.derly.parcial_3.dto.request.EmpleadoRequestDto;
import com.derly.parcial_3.dto.response.EmpleadoResponseDto;
import com.derly.parcial_3.entity.Empleado;
import com.derly.parcial_3.entity.Rol;
import com.derly.parcial_3.exception.RecursoNoEncontradoException;
import com.derly.parcial_3.mapper.EmpleadoMapper;
import com.derly.parcial_3.repository.EmpleadoRepository;
import com.derly.parcial_3.repository.RolRepository;
import com.derly.parcial_3.service.EmpleadoService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final RolRepository rolRepository;

    public EmpleadoServiceImpl(EmpleadoRepository empleadoRepository,
                               RolRepository rolRepository) {
        this.empleadoRepository = empleadoRepository;
        this.rolRepository = rolRepository;
    }

    @Override
    @Transactional
    public EmpleadoResponseDto crear(EmpleadoRequestDto dto) {
        Rol rol = rolRepository.findById(dto.idrol_fk())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Rol no encontrado con id: " + dto.idrol_fk()
                ));

        Empleado empleado = EmpleadoMapper.toEntity(dto);
        empleado.setRoles(rol);
        Empleado guardado = empleadoRepository.save(empleado);
        return EmpleadoMapper.toResponseDto(guardado);
    }

    @Override
    public List<EmpleadoResponseDto> listar() {
        return empleadoRepository.findAll()
                .stream()
                .map(EmpleadoMapper::toResponseDto)
                .toList();
    }

    @Override
    public EmpleadoResponseDto buscarPorId(Long id) {
        return empleadoRepository.findById(id)
                .map(EmpleadoMapper::toResponseDto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Empleado no encontrado con id: " + id
                ));
    }

    @Override
    @Transactional
    public EmpleadoResponseDto actualizar(Long id, EmpleadoRequestDto dto) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Empleado no encontrado con id: " + id
                ));

        if (!empleado.getRoles().getIdrol().equals(dto.idrol_fk())) {
            Rol nuevaRol = rolRepository.findById(dto.idrol_fk())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Nuevo rol no encontrado"
                    ));
            empleado.setRoles(nuevaRol);
        }

        EmpleadoMapper.updateEntity(empleado, dto);
        Empleado actualizado = empleadoRepository.save(empleado);

        return EmpleadoMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Empleado no encontrado con id: " + id
                ));
        empleadoRepository.delete(empleado);
    }
}
