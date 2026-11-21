package com.cadena.domain;

import com.cadena.domain.enums.EstadoPago;
import com.cadena.domain.enums.MetodoPago;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad que representa la tabla 'pago'.
 * Relación 1:1 con pedido para prevenir cobros duplicados.
 */
public class Pago {
    private Integer idPago;
    private Integer idPedido;
    private MetodoPago metodoPago;
    private BigDecimal monto;
    private EstadoPago estadoPago;
    private String referenciaUnica;
    private LocalDateTime fechaPago;

    public Pago() {
        this.estadoPago = EstadoPago.PENDIENTE;
        this.monto = BigDecimal.ZERO;
        this.fechaPago = LocalDateTime.now();
    }

    public Pago(Integer idPago, Integer idPedido, MetodoPago metodoPago, 
                BigDecimal monto, EstadoPago estadoPago, String referenciaUnica, 
                LocalDateTime fechaPago) {
        this.idPago = idPago;
        this.idPedido = idPedido;
        this.metodoPago = metodoPago;
        this.monto = (monto != null) ? monto : BigDecimal.ZERO;
        this.estadoPago = (estadoPago != null) ? estadoPago : EstadoPago.PENDIENTE;
        this.referenciaUnica = referenciaUnica;
        this.fechaPago = (fechaPago != null) ? fechaPago : LocalDateTime.now();
    }

    public Integer getIdPago() {
        return idPago;
    }

    public void setIdPago(Integer idPago) {
        this.idPago = idPago;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public EstadoPago getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(EstadoPago estadoPago) {
        this.estadoPago = estadoPago;
    }

    public String getReferenciaUnica() {
        return referenciaUnica;
    }

    public void setReferenciaUnica(String referenciaUnica) {
        this.referenciaUnica = referenciaUnica;
    }

    public LocalDateTime getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }
}
