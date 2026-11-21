package com.cadena.domain;

import com.cadena.domain.enums.EstadoPedido;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa la tabla 'pedido'.
 * Raíz de agregación para detalles, pagos y despachos.
 */
public class Pedido {
    private Integer idPedido;
    private String codigoSeguimiento;
    private Integer idSucursal;
    private Integer idCanal;
    private Integer idUsuario; // NULLABLE para comensal invitado
    private String nombreCliente;
    private String telefonoCliente;
    private String numeroMesa;
    private EstadoPedido estadoActual;
    private BigDecimal subtotal;
    private BigDecimal descuento;
    private BigDecimal total;
    private LocalDateTime fechaCreacion;

    // Colección de ítems que componen el pedido en memoria
    private List<DetallePedido> detalles;

    public Pedido() {
        this.estadoActual = EstadoPedido.REGISTRADO;
        this.subtotal = BigDecimal.ZERO;
        this.descuento = BigDecimal.ZERO;
        this.total = BigDecimal.ZERO;
        this.fechaCreacion = LocalDateTime.now();
        this.detalles = new ArrayList<>();
    }

    public Pedido(Integer idPedido, String codigoSeguimiento, Integer idSucursal, 
                  Integer idCanal, Integer idUsuario, String nombreCliente, 
                  String telefonoCliente, String numeroMesa, EstadoPedido estadoActual, 
                  BigDecimal subtotal, BigDecimal descuento, BigDecimal total, 
                  LocalDateTime fechaCreacion) {
        this.idPedido = idPedido;
        this.codigoSeguimiento = codigoSeguimiento;
        this.idSucursal = idSucursal;
        this.idCanal = idCanal;
        this.idUsuario = idUsuario;
        this.nombreCliente = nombreCliente;
        this.telefonoCliente = telefonoCliente;
        this.numeroMesa = numeroMesa;
        this.estadoActual = (estadoActual != null) ? estadoActual : EstadoPedido.REGISTRADO;
        this.subtotal = (subtotal != null) ? subtotal : BigDecimal.ZERO;
        this.descuento = (descuento != null) ? descuento : BigDecimal.ZERO;
        this.total = (total != null) ? total : BigDecimal.ZERO;
        this.fechaCreacion = (fechaCreacion != null) ? fechaCreacion : LocalDateTime.now();
        this.detalles = new ArrayList<>();
    }

    public void recalcularTotales() {
        BigDecimal sumSubtotal = BigDecimal.ZERO;
        for (DetallePedido item : detalles) {
            sumSubtotal = sumSubtotal.add(item.calcularSubtotal());
        }
        this.subtotal = sumSubtotal;
        if (this.descuento == null) {
            this.descuento = BigDecimal.ZERO;
        }
        this.total = this.subtotal.subtract(this.descuento);
        if (this.total.compareTo(BigDecimal.ZERO) < 0) {
            this.total = BigDecimal.ZERO;
        }
    }

    public void agregarDetalle(DetallePedido detalle) {
        this.detalles.add(detalle);
        recalcularTotales();
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public String getCodigoSeguimiento() {
        return codigoSeguimiento;
    }

    public void setCodigoSeguimiento(String codigoSeguimiento) {
        this.codigoSeguimiento = codigoSeguimiento;
    }

    public Integer getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(Integer idSucursal) {
        this.idSucursal = idSucursal;
    }

    public Integer getIdCanal() {
        return idCanal;
    }

    public void setIdCanal(Integer idCanal) {
        this.idCanal = idCanal;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public String getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(String numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public EstadoPedido getEstadoActual() {
        return estadoActual;
    }

    public void setEstadoActual(EstadoPedido estadoActual) {
        this.estadoActual = estadoActual;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public void setDescuento(BigDecimal descuento) {
        this.descuento = descuento;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
        recalcularTotales();
    }

    @Override
    public String toString() {
        return "Pedido " + codigoSeguimiento + " [" + estadoActual + "] - Total: S/ " + total;
    }
}
