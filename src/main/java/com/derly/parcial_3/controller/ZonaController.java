package com.derly.parcial_3.controller;

import com.derly.parcial_3.dto.request.ZonaRequestDto;
import com.derly.parcial_3.dto.response.ZonaResponseDto;
import com.derly.parcial_3.service.ZonaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zonas")
public class ZonaController {

    private final ZonaService zonaService;

    public ZonaController(ZonaService zonaService) {
        this.zonaService = zonaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ZonaResponseDto crear(@Valid @RequestBody ZonaRequestDto dto) {
        return zonaService.crear(dto);
    }

    @GetMapping
    public List<ZonaResponseDto> listar() {
        return zonaService.listar();
    }

    @GetMapping("/{id}")
    public ZonaResponseDto buscarPorId(@PathVariable Long id) {
        return zonaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ZonaResponseDto actualizar(@PathVariable Long id,
                                      @Valid @RequestBody ZonaRequestDto dto) {
        return zonaService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        zonaService.eliminar(id);
    }
}
