package com.derly.parcial_3.service.impl;

import com.derly.parcial_3.dto.request.RolRequestDto;
import com.derly.parcial_3.dto.response.RolResponseDto;
import com.derly.parcial_3.entity.Rol;
import com.derly.parcial_3.exception.RecursoNoEncontradoException;
import com.derly.parcial_3.mapper.RolMapper;
import com.derly.parcial_3.repository.RolRepository;
import com.derly.parcial_3.service.RolService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolServiceImpl implements RolService {

    private final RolRepository rolRepository;

    public RolServiceImpl(RolRepository rolRepository){
        this.rolRepository = rolRepository;
    }

    @Override
    @Transactional
    public RolResponseDto crear(RolRequestDto dto) {
        Rol rol = RolMapper.toEntity(dto);
        Rol guardado = rolRepository.save(rol);
        return RolMapper.toResponseDto(guardado);
    }

    @Override
    @Transactional
    public List<RolResponseDto> listar() {
        return rolRepository.findAll()
                .stream()
                .map(RolMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public RolResponseDto buscarPorId(Long id) {
        return rolRepository.findById(id)
                .map(RolMapper::toResponseDto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Rol no encontrado con id: " + id
                ));
    }

    @Override
    @Transactional
    public RolResponseDto actualizar(Long id, RolRequestDto dto) {
        Rol rol = rolRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Rol no encontrado con id: " + id
                ));

        RolMapper.updateEntity(rol, dto);
        Rol actualizado = rolRepository.save(rol);

        return RolMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Rol rol = rolRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Rol no encontrado con id: " + id
                ));
        rolRepository.delete(rol);
    }
}
