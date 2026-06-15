package com.idat.almacen.service;

import java.util.List;
import com.idat.almacen.model.Rol;

public interface RolService {
    List<Rol> listar();
    Rol guardar(Rol rol);
    Rol buscarPorId(Integer id);
    void eliminar(Integer id);
}
