package com.cadena.events;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Patrón de Comportamiento: OBSERVER / EVENT BUS
 * Desacopla las áreas (Cocina, Caja, Almacén, Reparto) para reaccionar a cambios de estado.
 */
public class PedidoEventBus {
    private static volatile PedidoEventBus instancia;
    private final List<PedidoListener> listeners;

    private PedidoEventBus() {
        this.listeners = Collections.synchronizedList(new ArrayList<>());
    }

    public static PedidoEventBus getInstancia() {
        if (instancia == null) {
            synchronized (PedidoEventBus.class) {
                if (instancia == null) {
                    instancia = new PedidoEventBus();
                }
            }
        }
        return instancia;
    }

    public void registrarListener(PedidoListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removerListener(PedidoListener listener) {
        listeners.remove(listener);
    }

    public void publicar(PedidoEvent event) {
        synchronized (listeners) {
            for (PedidoListener listener : listeners) {
                try {
                    listener.onPedidoEvent(event);
                } catch (Exception e) {
                    System.err.println("[PedidoEventBus] Error notificando listener: " + e.getMessage());
                }
            }
        }
    }
}
