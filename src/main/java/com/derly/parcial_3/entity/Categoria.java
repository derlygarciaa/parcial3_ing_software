package com.derly.parcial_3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idcategoria;

    public enum tipo_cat {
        Uñas, Cejas
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Categoria.tipo_cat tipo;

    public Categoria(){
    }

    public Categoria(Long idcategoria, tipo_cat tipo){
        this.idcategoria = idcategoria;
        this.tipo = tipo;
    }

    public Long getIdcategoria() {
        return idcategoria;
    }

    public tipo_cat getTipo() {
        return tipo;
    }

    public void setIdcategoria(Long idcategoria) {
        this.idcategoria = idcategoria;
    }

    public void setTipo(tipo_cat tipo) {
        this.tipo = tipo;
    }
}
