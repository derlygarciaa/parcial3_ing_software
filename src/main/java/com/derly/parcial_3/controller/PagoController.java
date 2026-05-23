package com.derly.parcial_3.controller;

import com.derly.parcial_3.dto.request.PagoRequestDto;
import com.derly.parcial_3.dto.response.PagoResponseDto;
import com.derly.parcial_3.service.PagoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PagoResponseDto crear(@Valid @RequestBody PagoRequestDto dto) {
        return pagoService.crear(dto);
    }

    @GetMapping
    public List<PagoResponseDto> listar() {
        return pagoService.listar();
    }

    @GetMapping("/{id}")
    public PagoResponseDto buscarPorId(@PathVariable Long id) {
        return pagoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public PagoResponseDto actualizar(@PathVariable Long id,
                                      @Valid @RequestBody PagoRequestDto dto) {
        return pagoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        pagoService.eliminar(id);
    }
}
