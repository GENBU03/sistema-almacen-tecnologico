package com.idat.almacen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.idat.almacen.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // Buscar usuario por username para login
    Usuario findByUsername(String username);

    // Opcional: buscar por correo
    Usuario findByCorreo(String correo);
}
