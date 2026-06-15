package com.idat.almacen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.idat.almacen.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    // Esta consulta usa JPQL (clases Java), por lo que p.categoria.idCategorias
    // debe coincidir exactamente con el atributo en tu clase Categoria.
    @Query("SELECT MAX(p.codigo) FROM Producto p WHERE p.categoria.idCategorias = :categoriaId")
    String obtenerUltimoCodigoPorCategoria(@Param("categoriaId") Integer categoriaId);
    
    // Método adicional útil para buscar por código exacto
    Producto findByCodigo(String codigo);
}