    package com.derly.parcial_3.dto.response;

    import com.derly.parcial_3.entity.Servicio.tipo_serv;

    public record ServicioResponseDto(

            Long idservicio,
            tipo_serv tipo,
            Long idcategoria_fk, String nombreCategoria
    ) {
    }
