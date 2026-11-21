package com.cadena.domain;

import com.cadena.domain.enums.RolUsuario;

/**
 * Entidad que representa la tabla 'usuario'.
 */
public class Usuario {
    private Integer idUsuario;
    private Integer idSucursal;
    private String nombre;
    private String correo;
    private String passwordHash;
    private RolUsuario rol;
    private boolean activo;

    public Usuario() {
        this.activo = true;
    }

    public Usuario(Integer idUsuario, Integer idSucursal, String nombre, String correo, 
                   String passwordHash, RolUsuario rol, boolean activo) {
        this.idUsuario = idUsuario;
        this.idSucursal = idSucursal;
        this.nombre = nombre;
        this.correo = correo;
        this.passwordHash = passwordHash;
        this.rol = rol;
        this.activo = activo;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public RolUsuario getRol() {
        return rol;
    }

    public void setRol(RolUsuario rol) {
        this.rol = rol;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return nombre + " [" + rol + "]";
    }
}
