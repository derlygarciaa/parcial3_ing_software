package com.derly.parcial_3.dto.request;

import jakarta.validation.constraints.NotNull;
import com.derly.parcial_3.entity.Categoria.tipo_cat; //lo use para llamar el enum que uso para las cat

public record CategoriaRequestDto(

        @NotNull(message = "El tipo de categoría es obligatorio, elije uñas o cejas")
        tipo_cat tipo
) {
}
