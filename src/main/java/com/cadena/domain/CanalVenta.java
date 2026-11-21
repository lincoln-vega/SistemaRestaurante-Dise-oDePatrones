package com.cadena.domain;

import com.cadena.domain.enums.TipoFlujoCanal;
import java.math.BigDecimal;

/**
 * Entidad que representa la tabla 'canal_venta'.
 */
public class CanalVenta {
    private Integer idCanal;
    private String nombre;
    private TipoFlujoCanal tipoFlujo;
    private boolean requiereReparto;
    private BigDecimal descuentoBase;
    private boolean activo;

    public CanalVenta() {
        this.descuentoBase = BigDecimal.ZERO;
        this.activo = true;
    }

    public CanalVenta(Integer idCanal, String nombre, TipoFlujoCanal tipoFlujo, 
                      boolean requiereReparto, BigDecimal descuentoBase, boolean activo) {
        this.idCanal = idCanal;
        this.nombre = nombre;
        this.tipoFlujo = tipoFlujo;
        this.requiereReparto = requiereReparto;
        this.descuentoBase = (descuentoBase != null) ? descuentoBase : BigDecimal.ZERO;
        this.activo = activo;
    }

    public Integer getIdCanal() {
        return idCanal;
    }

    public void setIdCanal(Integer idCanal) {
        this.idCanal = idCanal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoFlujoCanal getTipoFlujo() {
        return tipoFlujo;
    }

    public void setTipoFlujo(TipoFlujoCanal tipoFlujo) {
        this.tipoFlujo = tipoFlujo;
    }

    public boolean isRequiereReparto() {
        return requiereReparto;
    }

    public void setRequiereReparto(boolean requiereReparto) {
        this.requiereReparto = requiereReparto;
    }

    public BigDecimal getDescuentoBase() {
        return descuentoBase;
    }

    public void setDescuentoBase(BigDecimal descuentoBase) {
        this.descuentoBase = descuentoBase;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return nombre + " (" + tipoFlujo + ")";
    }
}
