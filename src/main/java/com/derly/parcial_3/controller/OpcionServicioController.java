package com.derly.parcial_3.controller;

import com.derly.parcial_3.dto.request.OpcionServicioRequestDto;
import com.derly.parcial_3.dto.response.OpcionServicioResponseDto;
import com.derly.parcial_3.service.OpcionServicioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/opciones-servicios")
public class OpcionServicioController {

    private final OpcionServicioService opcionServicioService;

    public OpcionServicioController(OpcionServicioService opcionServicioService) {
        this.opcionServicioService = opcionServicioService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OpcionServicioResponseDto crear(@Valid @RequestBody OpcionServicioRequestDto dto) {
        return opcionServicioService.crear(dto);
    }

    @GetMapping
    public List<OpcionServicioResponseDto> listar() {
        return opcionServicioService.listar();
    }

    @GetMapping("/{id}")
    public OpcionServicioResponseDto buscarPorId(@PathVariable Long id) {
        return opcionServicioService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public OpcionServicioResponseDto actualizar(@PathVariable Long id,
                                                @Valid @RequestBody OpcionServicioRequestDto dto) {
        return opcionServicioService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        opcionServicioService.eliminar(id);
    }
}
