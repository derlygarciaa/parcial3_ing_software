package com.derly.parcial_3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idcita;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private LocalTime hora;

    public enum estado_citas {
        Pendiente, Confirmada, Completada, Cancelada
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private estado_citas estado;

    @ManyToOne
    @JoinColumn(name = "idcliente_fk", nullable = false)
    private Cliente clientes;

    public Cita() {
    }

    public Cita(Long idcita, LocalDate fecha, LocalTime hora, estado_citas estado, Cliente clientes) {
        this.idcita = idcita;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
        this.clientes = clientes;
    }

    public Long getIdcita() {
        return idcita;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public estado_citas getEstado() {
        return estado;
    }

    public Cliente getClientes() {
        return clientes;
    }

    public void setIdcita(Long idcita) {
        this.idcita = idcita;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public void setClientes(Cliente clientes) {
        this.clientes = clientes;
    }

    public void setEstado(estado_citas estado) {
        this.estado = estado;
    }
}
