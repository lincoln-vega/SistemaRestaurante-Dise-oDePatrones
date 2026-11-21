package com.cadena.events;

/**
 * Patrón de Comportamiento: OBSERVER (Listener Genérico)
 */
@FunctionalInterface
public interface PedidoListener {
    void onPedidoEvent(PedidoEvent event);
}
