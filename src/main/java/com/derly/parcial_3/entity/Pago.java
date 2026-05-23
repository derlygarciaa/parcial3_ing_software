package com.derly.parcial_3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "pagos")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idpago;

    @Column(nullable = false)
    private Double subtotal;

    @Column(nullable = false)
    private Double descuento;

    public enum metodo_pago {
        Transferencia, Efectivo
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Pago.metodo_pago metodo;

    @ManyToOne
    @JoinColumn(name = "idcita_fk", nullable = false)
    private Cita citas;

    public Pago() {
    }

    public Pago(Long idpago, Double subtotal, Double descuento, metodo_pago metodo, Cita citas){
        this.idpago = idpago;
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.metodo = metodo;
        this.citas = citas;
    }

    public Long getIdpago() {
        return idpago;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public Double getDescuento() {
        return descuento;
    }

    public metodo_pago getMetodo() {
        return metodo;
    }

    public Cita getCitas() {
        return citas;
    }

    public void setIdpago(Long idpago) {
        this.idpago = idpago;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public void setDescuento(Double descuento) {
        this.descuento = descuento;
    }

    public void setMetodo(metodo_pago metodo) {
        this.metodo = metodo;
    }

    public void setCitas(Cita citas) {
        this.citas = citas;
    }
}
