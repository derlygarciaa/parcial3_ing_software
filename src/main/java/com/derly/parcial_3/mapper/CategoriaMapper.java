package com.derly.parcial_3.mapper;

import com.derly.parcial_3.dto.request.CategoriaRequestDto;
import com.derly.parcial_3.dto.response.CategoriaResponseDto;
import com.derly.parcial_3.entity.Categoria;

public class CategoriaMapper {

    private CategoriaMapper(){
    }

    public static Categoria toEntity(CategoriaRequestDto dto){
        Categoria categoria = new Categoria();
        categoria.setTipo(dto.tipo());
        return categoria;
    }

    public static CategoriaResponseDto toResponseDto(Categoria categoria){
        return new CategoriaResponseDto(
                categoria.getIdcategoria(),
                categoria.getTipo()
        );
    }

    public static void updateEntity(Categoria categoria,CategoriaRequestDto dto){
        categoria.setTipo(dto.tipo());
    }
}
