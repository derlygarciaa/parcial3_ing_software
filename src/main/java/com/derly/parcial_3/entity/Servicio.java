package com.derly.parcial_3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "servicios")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idservicio;

    public enum tipo_serv {
        Manicure, Pedicure, Diseño_Cejas
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Servicio.tipo_serv tipo;

    @ManyToOne
    @JoinColumn(name = "idcategoria_fk", nullable = false)
    private Categoria categorias;

    public Servicio() {
    }

    public Servicio(Long idservicio, tipo_serv tipo, Categoria categorias) {
        this.idservicio = idservicio;
        this.tipo = tipo;
        this.categorias = categorias;
    }

    public Long getIdservicio() {
        return idservicio;
    }

    public tipo_serv getTipo() {
        return tipo;
    }

    public Categoria getCategorias() {
        return categorias;
    }

    public void setIdservicio(Long idservicio) {
        this.idservicio = idservicio;
    }

    public void setTipo(tipo_serv tipo) {
        this.tipo = tipo;
    }

    public void setCategorias(Categoria categorias) {
        this.categorias = categorias;
    }
}
