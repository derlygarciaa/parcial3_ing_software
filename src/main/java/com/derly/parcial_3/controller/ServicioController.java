package com.derly.parcial_3.controller;

import com.derly.parcial_3.dto.request.ServicioRequestDto;
import com.derly.parcial_3.dto.response.ServicioResponseDto;
import com.derly.parcial_3.service.ServicioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicios")
public class ServicioController {

    private final ServicioService servicioService;

    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServicioResponseDto crear(@Valid @RequestBody ServicioRequestDto dto) {
        return servicioService.crear(dto);
    }

    @GetMapping
    public List<ServicioResponseDto> listar() {
        return servicioService.listar();
    }

    @GetMapping("/{id}")
    public ServicioResponseDto buscarPorId(@PathVariable Long id) {
        return servicioService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ServicioResponseDto actualizar(@PathVariable Long id,
                                          @Valid @RequestBody ServicioRequestDto dto) {
        return servicioService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        servicioService.eliminar(id);
    }
}
