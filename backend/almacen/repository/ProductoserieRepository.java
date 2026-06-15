package com.idat.almacen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.idat.almacen.model.Productoserie;

@Repository
public interface ProductoserieRepository extends JpaRepository<Productoserie, Integer> {

}