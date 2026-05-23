package com.derly.parcial_3.service.impl;

import com.derly.parcial_3.dto.request.DetalleCitaRequestDto;
import com.derly.parcial_3.dto.response.DetalleCitaResponseDto;
import com.derly.parcial_3.entity.*;
import com.derly.parcial_3.exception.RecursoNoEncontradoException;
import com.derly.parcial_3.mapper.DetalleCitaMapper;
import com.derly.parcial_3.repository.*;
import com.derly.parcial_3.service.DetalleCitaService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleCitaServiceImpl implements DetalleCitaService {

    private final DetalleCitaRepository detalleCitaRepository;
    private final CitaRepository citaRepository;
    private final OpcionServicioRepository opcionServicioRepository;
    private final EmpleadoRepository empleadoRepository;

    public DetalleCitaServiceImpl(DetalleCitaRepository detalleCitaRepository,
                                  CitaRepository citaRepository,
                                  OpcionServicioRepository opcionServicioRepository,
                                  EmpleadoRepository empleadoRepository){
        this.detalleCitaRepository = detalleCitaRepository;
        this.citaRepository = citaRepository;
        this.opcionServicioRepository = opcionServicioRepository;
        this.empleadoRepository = empleadoRepository;
    }

    @Override
    @Transactional
    public DetalleCitaResponseDto crear(DetalleCitaRequestDto dto){
        Cita cita = citaRepository.findById(dto.idcita_fk()) //validar que la cita exista
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cita no encontrada con id: " + dto.idcita_fk()
                ));

        Opcion_servicio opcionServicio = opcionServicioRepository.findById(dto.idopcion_fk()) //validar que la opcion exista
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Opcion de servicio no encontrada con id: " + dto.idopcion_fk()
                ));

        Empleado empleado = empleadoRepository.findById(dto.idempleado_fk()) //validar que el empleado exita
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Empleado no encontrado con id: " + dto.idempleado_fk()
                ));

        Detalle_cita detalleCita = DetalleCitaMapper.toEntity(dto);
        detalleCita.setCitas(cita);
        detalleCita.setOpciones_servicio(opcionServicio);
        detalleCita.setEmpleados(empleado);
        Detalle_cita guardado = detalleCitaRepository.save(detalleCita);
        return DetalleCitaMapper.toResponseDto(guardado);
    }

    @Override
    public List<DetalleCitaResponseDto> listar() {
        return detalleCitaRepository.findAll()
                .stream()
                .map(DetalleCitaMapper::toResponseDto)
                .toList();
    }

    @Override
    public DetalleCitaResponseDto buscarPorId(Long id) {
        return detalleCitaRepository.findById(id)
                .map(DetalleCitaMapper::toResponseDto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Detalle de cita no encontrado con id: " + id
                ));
    }

    @Override
    @Transactional
    public DetalleCitaResponseDto actualizar(Long id, DetalleCitaRequestDto dto) {
        Detalle_cita detalleCita = detalleCitaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Detalle de cita no encontrado con id: " + id
                ));

        if (!detalleCita.getCitas().getIdcita().equals(dto.idcita_fk())) {
            Cita nuevaCita = citaRepository.findById(dto.idcita_fk())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Nueva cita no encontrada"
                    ));
            detalleCita.setCitas(nuevaCita);
        }

        if (!detalleCita.getOpciones_servicio().getIdopciones().equals(dto.idopcion_fk())) {
            Opcion_servicio nuevaOpcion = opcionServicioRepository.findById(dto.idopcion_fk())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Nueva opcion no encontrada"
                    ));
            detalleCita.setOpciones_servicio(nuevaOpcion);
        }

        if (!detalleCita.getEmpleados().getIdempleado().equals(dto.idempleado_fk())) {
            Empleado nuevoEmpleado = empleadoRepository.findById(dto.idempleado_fk())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Nuevo empleado no encontrado"
                    ));
            detalleCita.setEmpleados(nuevoEmpleado);
        }

        DetalleCitaMapper.updateEntity(detalleCita, dto);
        Detalle_cita actualizado = detalleCitaRepository.save(detalleCita);

        return DetalleCitaMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Detalle_cita detalleCita = detalleCitaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Detalle no encontrado con id: " + id
                ));
        detalleCitaRepository.delete(detalleCita);
    }
}
