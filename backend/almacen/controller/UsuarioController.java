package com.idat.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.idat.almacen.model.Usuario;
import com.idat.almacen.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // LISTAR
    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listar();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Integer id) {
        return usuarioService.buscarPorId(id);
    }

    // CREAR
    @PostMapping
    public Usuario guardar(@RequestBody Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioService.guardar(usuario);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Integer id,
                               @RequestBody Usuario usuario) {
        Usuario existente = usuarioService.buscarPorId(id);
        existente.setNombre(usuario.getNombre());
        existente.setUsername(usuario.getUsername());
        existente.setCorreo(usuario.getCorreo());
        existente.setEstado(usuario.getEstado());
        existente.setRol(usuario.getRol());

        if (usuario.getPassword() != null && !usuario.getPassword().isEmpty()) {
            existente.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }

        return usuarioService.guardar(existente);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        usuarioService.eliminar(id);
    }
}
