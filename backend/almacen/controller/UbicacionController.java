package com.idat.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.idat.almacen.model.Ubicacion;
import com.idat.almacen.service.UbicacionService;

@RestController
@RequestMapping("/api/ubicaciones")
@CrossOrigin(origins = "*")
public class UbicacionController {

    @Autowired
    private UbicacionService ubicacionService;

    // LISTAR
    @GetMapping
    public List<Ubicacion> listar() {
        return ubicacionService.listar();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Ubicacion buscar(@PathVariable Integer id) {
        return ubicacionService.buscarPorId(id);
    }

    // CREAR
    @PostMapping
    public Ubicacion guardar(@RequestBody Ubicacion ubicacion) {
        return ubicacionService.guardar(ubicacion);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Ubicacion actualizar(@PathVariable Integer id,
                                @RequestBody Ubicacion ubicacion) {
        Ubicacion existente = ubicacionService.buscarPorId(id);
        existente.setNombre(ubicacion.getNombre());
        existente.setEstado(ubicacion.getEstado());
        existente.setDescripcion(ubicacion.getDescripcion());
        return ubicacionService.guardar(existente);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        ubicacionService.eliminar(id);
    }
}
