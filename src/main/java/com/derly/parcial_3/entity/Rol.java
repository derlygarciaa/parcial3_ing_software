package com.derly.parcial_3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idrol;

    @Column(nullable = false)
    private String tipo;

    public Rol() {
    }

    public Rol(Long idrol, String tipo) {
        this.idrol = idrol;
        this.tipo = tipo;
    }

    public Long getIdrol() {
        return idrol;
    }

    public String getTipo() {
        return tipo;
    }

    public void setIdrol(Long idrol) {
        this.idrol = idrol;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
