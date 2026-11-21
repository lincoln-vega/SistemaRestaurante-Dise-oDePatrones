package com.cadena.domain.repository;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz genérica para la capa de persistencia (Principio DIP de SOLID).
 */
public interface CrudRepository<T, ID> {
    T guardar(T entidad);
    Optional<T> buscarPorId(ID id);
    List<T> listarTodos();
    void eliminar(ID id);
}
