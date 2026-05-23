package com.derly.parcial_3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idcliente;

    @Column(nullable = false, length = 100)
    private String nombres;

    @Column(nullable = false, length = 10)
    private String telefono;

    @Column(nullable = false)
    private Boolean estado;

    public Cliente() {
    }

    public Cliente(Long idcliente, String nombres, String telefono, Boolean estado) {
        this.idcliente = idcliente;
        this.nombres = nombres;
        this.telefono = telefono;
        this.estado = estado;
    }

    public Long getIdcliente() {
        return idcliente;
    }

    public String getNombres() {
        return nombres;
    }

    public String getTelefono() {
        return telefono;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setIdcliente(Long idcliente) {
        this.idcliente = idcliente;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}
