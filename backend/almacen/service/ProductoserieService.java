package com.idat.almacen.service;

import java.util.List;
import com.idat.almacen.model.Productoserie;

public interface ProductoserieService {

    List<Productoserie> listar();

    Productoserie guardar(Productoserie serie);

    Productoserie buscarPorId(Integer id);

    void eliminar(Integer id);
}