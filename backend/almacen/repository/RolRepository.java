package com.idat.almacen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.idat.almacen.model.Rol;

public interface RolRepository extends JpaRepository<Rol, Integer> {
    // Buscar rol por nombre
    Rol findByNombre(String nombre);
}
