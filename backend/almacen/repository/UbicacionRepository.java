package com.idat.almacen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.idat.almacen.model.Ubicacion;

public interface UbicacionRepository extends JpaRepository<Ubicacion, Integer> {
    // Puedes agregar búsquedas por nombre si deseas
    Ubicacion findByNombre(String nombre);
}
