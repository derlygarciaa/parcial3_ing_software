package com.derly.parcial_3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

import java.time.LocalTime;

@Entity
@Table(name = "opciones_servicio")
public class Opcion_servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idopciones;

    public enum tipo_opc {
        Semipermanente, Acrilicas, Tradicional, Personalizado, _3D,Press_on, Gena, Hilo, Cera
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Opcion_servicio.tipo_opc tipo;

    @Column(nullable = false)
    private LocalTime duracion;

    @Column(nullable = false)
    private Double precio;

    @ManyToOne
    @JoinColumn(name = "idservicio_fk", nullable = false)
    private Servicio servicios;

    public Opcion_servicio() {
    }

    public Opcion_servicio(Long idopciones, tipo_opc tipo, LocalTime duracion, Double precio, Servicio servicios) {
        this.idopciones = idopciones;
        this.tipo = tipo;
        this.duracion = duracion;
        this.precio = precio;
        this.servicios = servicios;
    }

    public Long getIdopciones() {
        return idopciones;
    }

    public tipo_opc getTipo() {
        return tipo;
    }

    public LocalTime getDuracion() {
        return duracion;
    }

    public Double getPrecio() {
        return precio;
    }

    public Servicio getServicios() {
        return servicios;
    }

    public void setIdopciones(Long idopciones) {
        this.idopciones = idopciones;
    }

    public void setTipo(tipo_opc tipo) {
        this.tipo = tipo;
    }

    public void setDuracion(LocalTime duracion) {
        this.duracion = duracion;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public void setServicios(Servicio servicios) {
        this.servicios = servicios;
    }
}
