package com.cadena.domain;

/**
 * Entidad que representa la tabla 'sucursal'.
 */
public class Sucursal {
    private Integer idSucursal;
    private String nombre;
    private String ciudad;
    private String direccion;
    private boolean activo;

    public Sucursal() {
        this.activo = true;
    }

    public Sucursal(Integer idSucursal, String nombre, String ciudad, String direccion, boolean activo) {
        this.idSucursal = idSucursal;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.activo = activo;
    }

    public Integer getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(Integer idSucursal) {
        this.idSucursal = idSucursal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return nombre + " (" + ciudad + ")";
    }
}
