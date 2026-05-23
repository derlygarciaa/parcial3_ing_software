package com.derly.parcial_3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "zonas")
public class Zona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idzona;

    public enum tipo_zn {
        Manos, Pies, Rostro
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Zona.tipo_zn tipo;

    public Zona() {
    }

    public Zona(Long idzona, tipo_zn tipo) {
        this.idzona = idzona;
        this.tipo = tipo;
    }

    public tipo_zn getTipo() {
        return tipo;
    }

    public Long getIdzona() {
        return idzona;
    }

    public void setIdzona(Long idzona) {
        this.idzona = idzona;
    }

    public void setTipo(tipo_zn tipo) {
        this.tipo = tipo;
    }
}
