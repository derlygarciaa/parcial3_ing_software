package com.derly.parcial_3.controller;

import com.derly.parcial_3.dto.request.CitaRequestDto;
import com.derly.parcial_3.dto.response.CitaResponseDto;
import com.derly.parcial_3.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CitaResponseDto crear(@Valid @RequestBody CitaRequestDto dto) {
        return citaService.crear(dto);
    }

    @GetMapping
    public List<CitaResponseDto> listar() {
        return citaService.listar();
    }

    @GetMapping("/{id}")
    public CitaResponseDto buscarPorId(@PathVariable Long id) {
        return citaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public CitaResponseDto actualizar(@PathVariable Long id,
                                      @Valid @RequestBody CitaRequestDto dto) {
        return citaService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        citaService.eliminar(id);
    }
}
