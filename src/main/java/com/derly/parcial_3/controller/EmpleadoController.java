package com.derly.parcial_3.controller;

import com.derly.parcial_3.dto.request.EmpleadoRequestDto;
import com.derly.parcial_3.dto.response.EmpleadoResponseDto;
import com.derly.parcial_3.service.EmpleadoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmpleadoResponseDto crear(@Valid @RequestBody EmpleadoRequestDto dto) {
        return empleadoService.crear(dto);
    }

    @GetMapping
    public List<EmpleadoResponseDto> listar() {
        return empleadoService.listar();
    }

    @GetMapping("/{id}")
    public EmpleadoResponseDto buscarPorId(@PathVariable Long id) {
        return empleadoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public EmpleadoResponseDto actualizar(@PathVariable Long id,
                                          @Valid @RequestBody EmpleadoRequestDto dto) {
        return empleadoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        empleadoService.eliminar(id);
    }
}
