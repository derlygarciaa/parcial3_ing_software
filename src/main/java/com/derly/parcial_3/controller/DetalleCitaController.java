package com.derly.parcial_3.controller;

import com.derly.parcial_3.dto.request.DetalleCitaRequestDto;
import com.derly.parcial_3.dto.response.DetalleCitaResponseDto;
import com.derly.parcial_3.service.DetalleCitaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles-citas")
public class DetalleCitaController {

    private final DetalleCitaService detalleCitaService;

    public DetalleCitaController(DetalleCitaService detalleCitaService) {
        this.detalleCitaService = detalleCitaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DetalleCitaResponseDto crear(@Valid @RequestBody DetalleCitaRequestDto dto) {
        return detalleCitaService.crear(dto);
    }

    @GetMapping
    public List<DetalleCitaResponseDto> listar() {
        return detalleCitaService.listar();
    }

    @GetMapping("/{id}")
    public DetalleCitaResponseDto buscarPorId(@PathVariable Long id) {
        return detalleCitaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public DetalleCitaResponseDto actualizar(@PathVariable Long id,
                                             @Valid @RequestBody DetalleCitaRequestDto dto) {
        return detalleCitaService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        detalleCitaService.eliminar(id);
    }
}
