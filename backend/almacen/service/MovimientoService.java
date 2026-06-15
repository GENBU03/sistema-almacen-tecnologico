package com.idat.almacen.service;

import java.util.List;
import com.idat.almacen.model.Movimiento;

public interface MovimientoService {
    List<Movimiento> listar();
    Movimiento registrarMovimiento(Movimiento movimiento);
    Movimiento buscarPorId(Integer id);
    void eliminar(Integer id);
    List<Movimiento> listarPorUsuario(Integer usuarioId);
    List<Movimiento> listarPorProducto(Integer productoId);
}
