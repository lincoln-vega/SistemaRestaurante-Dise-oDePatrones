package com.cadena.domain;

import com.cadena.domain.enums.EstadoAtencion;
import com.cadena.domain.enums.TipoEncuesta;
import java.time.LocalDateTime;

/**
 * Entidad que representa la tabla 'encuesta_reclamo'.
 */
public class EncuestaReclamo {
    private Integer idRegistro;
    private Integer idPedido;
    private TipoEncuesta tipo;
    private Integer calificacion; // 1 a 5 (nullable)
    private String comentario;
    private EstadoAtencion estadoAtencion;
    private LocalDateTime fechaRegistro;

    public EncuestaReclamo() {
        this.estadoAtencion = EstadoAtencion.REGISTRADO;
        this.fechaRegistro = LocalDateTime.now();
    }

    public EncuestaReclamo(Integer idRegistro, Integer idPedido, TipoEncuesta tipo, 
                           Integer calificacion, String comentario, 
                           EstadoAtencion estadoAtencion, LocalDateTime fechaRegistro) {
        this.idRegistro = idRegistro;
        this.idPedido = idPedido;
        this.tipo = tipo;
        this.calificacion = calificacion;
        this.comentario = comentario;
        this.estadoAtencion = (estadoAtencion != null) ? estadoAtencion : EstadoAtencion.REGISTRADO;
        this.fechaRegistro = (fechaRegistro != null) ? fechaRegistro : LocalDateTime.now();
    }

    public Integer getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(Integer idRegistro) {
        this.idRegistro = idRegistro;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public TipoEncuesta getTipo() {
        return tipo;
    }

    public void setTipo(TipoEncuesta tipo) {
        this.tipo = tipo;
    }

    public Integer getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Integer calificacion) {
        this.calificacion = calificacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public EstadoAtencion getEstadoAtencion() {
        return estadoAtencion;
    }

    public void setEstadoAtencion(EstadoAtencion estadoAtencion) {
        this.estadoAtencion = estadoAtencion;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
