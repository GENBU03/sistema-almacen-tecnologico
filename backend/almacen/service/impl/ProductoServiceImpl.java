
package com.idat.almacen.service.impl;
import java.util.List;
import com.idat.almacen.model.Producto;

public interface ProductoServiceImpl {

    List<Producto> listar();

    Producto guardar(Producto producto);

    Producto buscarPorId(Integer id);

    void eliminar(Integer id);
}