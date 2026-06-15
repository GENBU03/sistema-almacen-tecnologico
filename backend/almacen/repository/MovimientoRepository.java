package com.idat.almacen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.idat.almacen.model.Movimiento;
import java.util.List;

public interface MovimientoRepository extends JpaRepository<Movimiento, Integer> {
    // Listar movimientos por usuario
    List<Movimiento> findByUsuarioIdUsuarios(Integer usuarioId);

    // Listar movimientos por producto
   
    List<Movimiento> findByProductoId(Integer id);
}
