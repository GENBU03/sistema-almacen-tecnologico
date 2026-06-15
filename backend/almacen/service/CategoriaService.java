package com.idat.almacen.service;

import java.util.List;
import com.idat.almacen.model.Categoria;

public interface CategoriaService {
    List<Categoria> listar();
    Categoria guardar(Categoria categoria);
    Categoria buscarPorId(Integer id);
    void eliminar(Integer id);
}
