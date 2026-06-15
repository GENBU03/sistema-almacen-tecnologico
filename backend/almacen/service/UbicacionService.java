package com.idat.almacen.service;

import java.util.List;
import com.idat.almacen.model.Ubicacion;

public interface UbicacionService {
    List<Ubicacion> listar();
    Ubicacion guardar(Ubicacion ubicacion);
    Ubicacion buscarPorId(Integer id);
    void eliminar(Integer id);
}
