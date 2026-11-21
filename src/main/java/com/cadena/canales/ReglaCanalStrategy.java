package com.cadena.canales;

import com.cadena.domain.Pedido;
import java.math.BigDecimal;

/**
 * Patrón de Comportamiento: STRATEGY
 * Define la regla de cálculo de precios, descuentos y recargos según el canal.
 */
public interface ReglaCanalStrategy {
    BigDecimal calcularDescuento(Pedido pedido);
    BigDecimal calcularCostoEnvio(Pedido pedido);
    boolean validaMesaOpcional();
    boolean requiereDireccionEnvio();
}
