package com.idat.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.idat.almacen.model.Rol;
import com.idat.almacen.service.RolService;

@RestController
@RequestMapping("/api/roles")
@CrossOrigin(origins = "*")
public class RolController {

    @Autowired
    private RolService rolService;

    // LISTAR
    @GetMapping
    public List<Rol> listar() {
        return rolService.listar();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Rol buscar(@PathVariable Integer id) {
        return rolService.buscarPorId(id);
    }

    // CREAR
    @PostMapping
    public Rol guardar(@RequestBody Rol rol) {
        return rolService.guardar(rol);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Rol actualizar(@PathVariable Integer id,
                          @RequestBody Rol rol) {
        Rol existente = rolService.buscarPorId(id);
        existente.setNombre(rol.getNombre());
        existente.setEstado(rol.getEstado());
        return rolService.guardar(existente);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        rolService.eliminar(id);
    }
}
