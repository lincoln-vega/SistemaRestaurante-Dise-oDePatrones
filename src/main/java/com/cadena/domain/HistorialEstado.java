package com.cadena.domain;

import com.cadena.domain.enums.AreaNegocio;
import java.time.LocalDateTime;

/**
 * Entidad que representa la tabla 'historial_estado'.
 * Registra cronológicamente cada cambio de estado y área (trazabilidad total).
 */
public class HistorialEstado {
    private Integer idHistorial;
    private Integer idPedido;
    private String estado;
    private AreaNegocio area;
    private Integer idUsuario; // NULLABLE si fue automático por sistema
    private LocalDateTime fechaHora;

    public HistorialEstado() {
        this.fechaHora = LocalDateTime.now();
    }

    public HistorialEstado(Integer idHistorial, Integer idPedido, String estado, 
                           AreaNegocio area, Integer idUsuario, LocalDateTime fechaHora) {
        this.idHistorial = idHistorial;
        this.idPedido = idPedido;
        this.estado = estado;
        this.area = area;
        this.idUsuario = idUsuario;
        this.fechaHora = (fechaHora != null) ? fechaHora : LocalDateTime.now();
    }

    public Integer getIdHistorial() {
        return idHistorial;
    }

    public void setIdHistorial(Integer idHistorial) {
        this.idHistorial = idHistorial;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public AreaNegocio getArea() {
        return area;
    }

    public void setArea(AreaNegocio area) {
        this.area = area;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }
}
