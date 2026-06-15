package com.idat.almacen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.idat.almacen.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
