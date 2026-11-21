package com.cadena.events;

import com.cadena.domain.Pedido;
import com.cadena.domain.enums.AreaNegocio;
import com.cadena.domain.enums.EstadoPedido;

/**
 * Evento disparado en el ciclo de vida del pedido.
 */
public class PedidoEvent {
    private final Pedido pedido;
    private final EstadoPedido nuevoEstado;
    private final AreaNegocio areaOrigen;
    private final String mensaje;

    public PedidoEvent(Pedido pedido, EstadoPedido nuevoEstado, AreaNegocio areaOrigen, String mensaje) {
        this.pedido = pedido;
        this.nuevoEstado = nuevoEstado;
        this.areaOrigen = areaOrigen;
        this.mensaje = mensaje;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public EstadoPedido getNuevoEstado() {
        return nuevoEstado;
    }

    public AreaNegocio getAreaOrigen() {
        return areaOrigen;
    }

    public String getMensaje() {
        return mensaje;
    }
}
