package com.derly.parcial_3.service.impl;

import com.derly.parcial_3.dto.request.CategoriaRequestDto;
import com.derly.parcial_3.dto.response.CategoriaResponseDto;
import com.derly.parcial_3.entity.Categoria;
import com.derly.parcial_3.exception.RecursoNoEncontradoException;
import com.derly.parcial_3.mapper.CategoriaMapper;
import com.derly.parcial_3.repository.CategoriaRepository;
import com.derly.parcial_3.service.CategoriaService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository){
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    @Transactional
    public CategoriaResponseDto crear(CategoriaRequestDto dto){
        Categoria categoria = CategoriaMapper.toEntity(dto);
        Categoria guardada = categoriaRepository.save(categoria);
        return CategoriaMapper.toResponseDto(guardada);
    }

    @Override
    public List<CategoriaResponseDto> listar() {
        return categoriaRepository.findAll()
                .stream()
                .map(CategoriaMapper::toResponseDto)
                .toList();
    }

    @Override
    public CategoriaResponseDto buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .map(CategoriaMapper::toResponseDto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoría no encontrada con id: " + id
                ));
    }

    @Override
    @Transactional
    public CategoriaResponseDto actualizar(Long id, CategoriaRequestDto dto) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoría no encontrada con id: " + id
                ));

        CategoriaMapper.updateEntity(categoria, dto);
        Categoria actualizada = categoriaRepository.save(categoria);

        return CategoriaMapper.toResponseDto(actualizada);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoría no encontrada con id: " + id
                ));
        categoriaRepository.delete(categoria);
    }
}