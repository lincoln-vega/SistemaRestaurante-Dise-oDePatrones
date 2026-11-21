package com.cadena.domain;

import com.cadena.domain.enums.EstadoEnvio;
import java.time.LocalDateTime;

/**
 * Entidad que representa la tabla 'reparto'.
 * Relación 1:1 con pedido para canales que requieren delivery.
 */
public class Reparto {
    private Integer idReparto;
    private Integer idPedido;
    private Integer idRepartidor; // NULLABLE si es plataforma externa
    private String plataformaExterna;
    private String direccionEntrega;
    private EstadoEnvio estadoEnvio;
    private LocalDateTime fechaEntrega;

    public Reparto() {
        this.estadoEnvio = EstadoEnvio.PENDIENTE_ASIGNACION;
    }

    public Reparto(Integer idReparto, Integer idPedido, Integer idRepartidor, 
                   String plataformaExterna, String direccionEntrega, 
                   EstadoEnvio estadoEnvio, LocalDateTime fechaEntrega) {
        this.idReparto = idReparto;
        this.idPedido = idPedido;
        this.idRepartidor = idRepartidor;
        this.plataformaExterna = plataformaExterna;
        this.direccionEntrega = direccionEntrega;
        this.estadoEnvio = (estadoEnvio != null) ? estadoEnvio : EstadoEnvio.PENDIENTE_ASIGNACION;
        this.fechaEntrega = fechaEntrega;
    }

    public Integer getIdReparto() {
        return idReparto;
    }

    public void setIdReparto(Integer idReparto) {
        this.idReparto = idReparto;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public Integer getIdRepartidor() {
        return idRepartidor;
    }

    public void setIdRepartidor(Integer idRepartidor) {
        this.idRepartidor = idRepartidor;
    }

    public String getPlataformaExterna() {
        return plataformaExterna;
    }

    public void setPlataformaExterna(String plataformaExterna) {
        this.plataformaExterna = plataformaExterna;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public EstadoEnvio getEstadoEnvio() {
        return estadoEnvio;
    }

    public void setEstadoEnvio(EstadoEnvio estadoEnvio) {
        this.estadoEnvio = estadoEnvio;
    }

    public LocalDateTime getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDateTime fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
}
