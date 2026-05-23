package com.derly.parcial_3.service.impl;

import com.derly.parcial_3.dto.request.PagoRequestDto;
import com.derly.parcial_3.dto.response.PagoResponseDto;
import com.derly.parcial_3.entity.Cita;
import com.derly.parcial_3.entity.Pago;
import com.derly.parcial_3.exception.RecursoNoEncontradoException;
import com.derly.parcial_3.mapper.PagoMapper;
import com.derly.parcial_3.repository.CitaRepository;
import com.derly.parcial_3.repository.PagoRepository;
import com.derly.parcial_3.service.PagoService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoServiceImpl implements PagoService {

    private final PagoRepository pagoRepository;
    private final CitaRepository citaRepository;

    public PagoServiceImpl(PagoRepository pagoRepository,
                           CitaRepository citaRepository) {
        this.pagoRepository = pagoRepository;
        this.citaRepository = citaRepository;
    }

    @Override
    @Transactional
    public PagoResponseDto crear(PagoRequestDto dto) {
        Cita cita = citaRepository.findById(dto.idcita_fk())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cita no encontrada con id: " + dto.idcita_fk()
                ));

        Pago pago = PagoMapper.toEntity(dto);
        pago.setCitas(cita);
        Pago guardado = pagoRepository.save(pago);
        return PagoMapper.toResponseDto(guardado);
    }

    @Override
    public List<PagoResponseDto> listar() {
        return pagoRepository.findAll()
                .stream()
                .map(PagoMapper::toResponseDto)
                .toList();
    }

    @Override
    public PagoResponseDto buscarPorId(Long id) {
        return pagoRepository.findById(id)
                .map(PagoMapper::toResponseDto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Pago no encontrado con id: " + id
                ));
    }

    @Override
    @Transactional
    public PagoResponseDto actualizar(Long id, PagoRequestDto dto) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se puede actualizar: Pago no encontrado con id: " + id
                ));

        if (!pago.getCitas().getIdcita().equals(dto.idcita_fk())) {
            Cita nuevaCita = citaRepository.findById(dto.idcita_fk())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Nueva cita no encontrada con id: " + dto.idcita_fk()
                    ));
            pago.setCitas(nuevaCita);
        }

        PagoMapper.updateEntity(pago, dto);
        Pago actualizado = pagoRepository.save(pago);

        return PagoMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Pago no encontrado con id: " + id
                ));
        pagoRepository.delete(pago);
    }
}
