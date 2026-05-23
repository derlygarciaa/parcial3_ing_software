package com.derly.parcial_3.controller;

import com.derly.parcial_3.dto.request.RolRequestDto;
import com.derly.parcial_3.dto.response.RolResponseDto;
import com.derly.parcial_3.service.RolService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RolController {

    private final RolService rolService;

    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RolResponseDto crear(@Valid @RequestBody RolRequestDto dto) {
        return rolService.crear(dto);
    }

    @GetMapping
    public List<RolResponseDto> listar() {
        return rolService.listar();
    }

    @GetMapping("/{id}")
    public RolResponseDto buscarPorId(@PathVariable Long id) {
        return rolService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public RolResponseDto actualizar(@PathVariable Long id,
                                     @Valid @RequestBody RolRequestDto dto) {
        return rolService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        rolService.eliminar(id);
    }
}
