package com.cadena.domain;

import java.math.BigDecimal;

/**
 * Entidad que representa la tabla 'detalle_pedido'.
 * Asegura 1FN al aislar cada producto, cantidad y notas de cocina.
 */
public class DetallePedido {
    private Integer idDetalle;
    private Integer idPedido;
    private Integer idProducto;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal costoExtra;
    private String modificaciones;
    private String notaCocina;

    public DetallePedido() {
        this.cantidad = 1;
        this.precioUnitario = BigDecimal.ZERO;
        this.costoExtra = BigDecimal.ZERO;
    }

    public DetallePedido(Integer idDetalle, Integer idPedido, Integer idProducto, 
                         int cantidad, BigDecimal precioUnitario, BigDecimal costoExtra, 
                         String modificaciones, String notaCocina) {
        this.idDetalle = idDetalle;
        this.idPedido = idPedido;
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.precioUnitario = (precioUnitario != null) ? precioUnitario : BigDecimal.ZERO;
        this.costoExtra = (costoExtra != null) ? costoExtra : BigDecimal.ZERO;
        this.modificaciones = modificaciones;
        this.notaCocina = notaCocina;
    }

    public BigDecimal calcularSubtotal() {
        BigDecimal unitarioConExtra = precioUnitario.add(costoExtra);
        return unitarioConExtra.multiply(BigDecimal.valueOf(cantidad));
    }

    public Integer getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(Integer idDetalle) {
        this.idDetalle = idDetalle;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getCostoExtra() {
        return costoExtra;
    }

    public void setCostoExtra(BigDecimal costoExtra) {
        this.costoExtra = costoExtra;
    }

    public String getModificaciones() {
        return modificaciones;
    }

    public void setModificaciones(String modificaciones) {
        this.modificaciones = modificaciones;
    }

    public String getNotaCocina() {
        return notaCocina;
    }

    public void setNotaCocina(String notaCocina) {
        this.notaCocina = notaCocina;
    }
}
