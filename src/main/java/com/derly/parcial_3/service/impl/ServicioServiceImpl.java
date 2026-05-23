package com.derly.parcial_3.service.impl;

import com.derly.parcial_3.dto.request.ServicioRequestDto;
import com.derly.parcial_3.dto.response.ServicioResponseDto;
import com.derly.parcial_3.entity.Categoria;
import com.derly.parcial_3.entity.Servicio;
import com.derly.parcial_3.exception.RecursoNoEncontradoException;
import com.derly.parcial_3.mapper.ServicioMapper;
import com.derly.parcial_3.repository.CategoriaRepository;
import com.derly.parcial_3.repository.ServicioRepository;
import com.derly.parcial_3.service.ServicioService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepository;
    private final CategoriaRepository categoriaRepository;

    public ServicioServiceImpl(ServicioRepository servicioRepository,
                               CategoriaRepository categoriaRepository){
        this.servicioRepository = servicioRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    @Transactional
    public ServicioResponseDto crear(ServicioRequestDto dto) {
        Categoria categoria = categoriaRepository.findById(dto.idcategoria_fk())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoria no encontrada con id: " + dto.idcategoria_fk()
                ));

        Servicio servicio = ServicioMapper.toEntity(dto);
        servicio.setCategorias(categoria);
        Servicio guardado = servicioRepository.save(servicio);
        return ServicioMapper.toResponseDto(guardado);
    }

    @Override
    public List<ServicioResponseDto> listar() {
        return servicioRepository.findAll()
                .stream()
                .map(ServicioMapper::toResponseDto)
                .toList();
    }

    @Override
    public ServicioResponseDto buscarPorId(Long id) {
        return servicioRepository.findById(id)
                .map(ServicioMapper::toResponseDto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Servicio no encontrado con id: " + id
                ));
    }

    @Override
    @Transactional
    public ServicioResponseDto actualizar(Long id, ServicioRequestDto dto) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Servicio no encontrado con id: " + id
                ));

        if (!servicio.getCategorias().getIdcategoria().equals(dto.idcategoria_fk())) {
            Categoria nuevaCat = categoriaRepository.findById(dto.idcategoria_fk())
                    .orElseThrow(() -> new RecursoNoEncontradoException("Nueva Categoría no encontrada"));
            servicio.setCategorias(nuevaCat);
        }

        ServicioMapper.updateEntity(servicio, dto);
        Servicio actualizado = servicioRepository.save(servicio);

        return ServicioMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Servicio no encontrado con id: " + id
                ));
        servicioRepository.delete(servicio);
    }
}
