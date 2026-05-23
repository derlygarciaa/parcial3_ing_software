package com.derly.parcial_3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@Table(name = "detalles_cita")
public class Detalle_cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long iddetalle;

    @Column(nullable = false)
    private LocalTime hora_inicio;

    @Column(nullable = false)
    private LocalTime hora_fin;

    @Column(nullable = false)
    private Double precio;

    @ManyToOne
    @JoinColumn(name = "idcita_fk", nullable = false)
    private Cita citas;

    @ManyToOne
    @JoinColumn(name = "idopcion_fk", nullable = false)
    private Opcion_servicio opciones_servicio;

    @ManyToOne
    @JoinColumn(name = "idempleado_fk", nullable = false)
    private Empleado empleados;

    public Detalle_cita() {
    }

    public  Detalle_cita(Long iddetalle, LocalTime hora_inicio, LocalTime hora_fin, Double precio, Cita citas, Opcion_servicio opciones_servicio, Empleado empleados) {
        this.iddetalle = iddetalle;
        this.hora_inicio = hora_inicio;
        this.hora_fin = hora_fin;
        this.precio = precio;
        this.citas = citas;
        this.opciones_servicio = opciones_servicio;
        this.empleados = empleados;
    }

    public Long getIddetalle() {
        return iddetalle;
    }

    public Double getPrecio() {
        return precio;
    }

    public LocalTime getHora_inicio() {
        return hora_inicio;
    }

    public LocalTime getHora_fin() {
        return hora_fin;
    }

    public Cita getCitas() {
        return citas;
    }

    public Opcion_servicio getOpciones_servicio() {
        return opciones_servicio;
    }

    public Empleado getEmpleados() {
        return empleados;
    }

    public void setIddetalle(Long iddetalle) {
        this.iddetalle = iddetalle;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public void setCitas(Cita citas) {
        this.citas = citas;
    }

    public void setOpciones_servicio(Opcion_servicio opciones_servicio) {
        this.opciones_servicio = opciones_servicio;
    }

    public void setEmpleados(Empleado empleados) {
        this.empleados = empleados;
    }

    public void setHora_inicio(LocalTime hora_inicio) {
        this.hora_inicio = hora_inicio;
    }

    public void setHora_fin(LocalTime hora_fin) {
        this.hora_fin = hora_fin;
    }
}
