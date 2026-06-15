package com.idat.almacen.service;

import java.util.List;
import com.idat.almacen.model.Usuario;

public interface UsuarioService {
    List<Usuario> listar();
    Usuario guardar(Usuario usuario);
    Usuario buscarPorId(Integer id);
    Usuario buscarPorUsername(String username);
    void eliminar(Integer id);
}
