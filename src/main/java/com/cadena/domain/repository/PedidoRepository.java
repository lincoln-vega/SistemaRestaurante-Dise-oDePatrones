package com.cadena.domain.repository;

import com.cadena.domain.Pedido;
import com.cadena.domain.enums.EstadoPedido;
import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends CrudRepository<Pedido, Integer> {
    Optional<Pedido> buscarPorCodigoSeguimiento(String codigo);
    List<Pedido> listarPorSucursalYEstado(Integer idSucursal, EstadoPedido estado);
}
