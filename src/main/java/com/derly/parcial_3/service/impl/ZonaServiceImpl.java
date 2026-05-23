package com.derly.parcial_3.service.impl;

import com.derly.parcial_3.dto.request.ZonaRequestDto;
import com.derly.parcial_3.dto.response.ZonaResponseDto;
import com.derly.parcial_3.entity.Zona;
import com.derly.parcial_3.exception.RecursoNoEncontradoException;
import com.derly.parcial_3.mapper.ZonaMapper;
import com.derly.parcial_3.repository.ZonaRepository;
import com.derly.parcial_3.service.ZonaService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZonaServiceImpl implements ZonaService {

    private final ZonaRepository zonaRepository;

    public ZonaServiceImpl(ZonaRepository zonaRepository){
        this.zonaRepository = zonaRepository;
    }

    @Override
    @Transactional
    public ZonaResponseDto crear(ZonaRequestDto dto){
        Zona zona = ZonaMapper.toEntity(dto);
        Zona guardada = zonaRepository.save(zona);
        return ZonaMapper.toResponseDto(guardada);
    }

    @Override
    public List<ZonaResponseDto> listar(){
        return zonaRepository.findAll()
                .stream()
                .map(ZonaMapper::toResponseDto)
                .toList();
    }

    @Override
    public ZonaResponseDto buscarPorId(Long id){
        return zonaRepository.findById(id)
                .map(ZonaMapper::toResponseDto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Zona no encontrada con id: " + id
                ));
    }

    @Override
    @Transactional
    public ZonaResponseDto actualizar(Long id, ZonaRequestDto dto){
        Zona zona = zonaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Zona no encontrada con id: " + id
                ));

        ZonaMapper.updateEntity(zona, dto);
        Zona actualizada = zonaRepository.save(zona);

        return ZonaMapper.toResponseDto(actualizada);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Zona zona = zonaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Zona no encontrada con id: " + id
                ));
        zonaRepository.delete(zona);
    }
}
