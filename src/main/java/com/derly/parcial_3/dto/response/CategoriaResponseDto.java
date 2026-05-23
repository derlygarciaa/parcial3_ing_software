package com.derly.parcial_3.dto.response;

import  com.derly.parcial_3.entity.Categoria.tipo_cat;

public record CategoriaResponseDto(

        Long idcategoria,
        tipo_cat tipo
) {
}
