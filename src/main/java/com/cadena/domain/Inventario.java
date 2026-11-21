package com.cadena.domain;

/**
 * Entidad que representa la tabla 'inventario'.
 */
public class Inventario {
    private Integer idInventario;
    private Integer idSucursal;
    private Integer idProducto;
    private int stockActual;
    private int stockMinimo;
    private boolean disponible;

    public Inventario() {
        this.stockMinimo = 5;
        this.disponible = true;
    }

    public Inventario(Integer idInventario, Integer idSucursal, Integer idProducto, 
                      int stockActual, int stockMinimo, boolean disponible) {
        this.idInventario = idInventario;
        this.idSucursal = idSucursal;
        this.idProducto = idProducto;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.disponible = disponible;
    }

    public Integer getIdInventario() {
        return idInventario;
    }

    public void setIdInventario(Integer idInventario) {
        this.idInventario = idInventario;
    }

    public Integer getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(Integer idSucursal) {
        this.idSucursal = idSucursal;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
        this.disponible = (stockActual > 0);
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
