package com.derly.parcial_3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "empleados")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idempleado;

    @Column(nullable = false, length = 100)
    private String nombres;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(nullable = false, length = 10)
    private String telefono;

    @Column(nullable = false, length = 100)
    private String contraseña;

    @Column(nullable = false)
    private Boolean estado;

    @ManyToOne
    @JoinColumn(name = "idrol_fk", nullable = false)
    private Rol roles;

    public Empleado() {
    }

    public Empleado(Long idempleado, String nombres, String username, String telefono, String contraseña, Boolean estado, Rol roles) {
        this.idempleado = idempleado;
        this.nombres = nombres;
        this.username = username;
        this.telefono = telefono;
        this.contraseña = contraseña;
        this.estado = estado;
        this.roles = roles;
    }

    public Long getIdempleado() {
        return idempleado;
    }

    public String getNombres() {
        return nombres;
    }

    public String getUsername() {
        return username;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getContraseña() {
        return contraseña;
    }

    public Boolean getEstado() {
        return estado;
    }

    public Rol getRoles() {
        return roles;
    }

    public void setIdempleado(Long idempleado) {
        this.idempleado = idempleado;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public void setRoles(Rol roles) {
        this.roles = roles;
    }
}
