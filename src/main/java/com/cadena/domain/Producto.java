package com.cadena.domain;

import com.cadena.domain.enums.TipoProducto;
import java.math.BigDecimal;

/**
 * Entidad que representa la tabla 'producto'.
 */
public class Producto {
    private Integer idProducto;
    private String nombre;
    private String categoria;
    private TipoProducto tipo;
    private String descripcion;
    private BigDecimal precioBase;
    private boolean activo;

    public Producto() {
        this.precioBase = BigDecimal.ZERO;
        this.activo = true;
    }

    public Producto(Integer idProducto, String nombre, String categoria, TipoProducto tipo, 
                    String descripcion, BigDecimal precioBase, boolean activo) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.precioBase = (precioBase != null) ? precioBase : BigDecimal.ZERO;
        this.activo = activo;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public TipoProducto getTipo() {
        return tipo;
    }

    public void setTipo(TipoProducto tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(BigDecimal precioBase) {
        this.precioBase = precioBase;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return nombre + " [S/ " + precioBase + "]";
    }
}
