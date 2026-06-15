package com.idat.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.idat.almacen.model.Productoserie;
import com.idat.almacen.service.ProductoserieService;

@RestController
@RequestMapping("/api/series")
@CrossOrigin(origins = "*")
public class ProductoserieController {

    @Autowired
    private ProductoserieService service;

    // LISTAR
    @GetMapping
    public List<Productoserie> listar() {
        return service.listar();
    }

    // GUARDAR
    @PostMapping
    public Productoserie guardar(@RequestBody Productoserie serie) {
        return service.guardar(serie);
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Productoserie buscar(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    // EDITAR
    @PutMapping("/{id}")
    public Productoserie actualizar(@PathVariable Integer id, @RequestBody Productoserie serie) {

        Productoserie serieExistente = service.buscarPorId(id);

        if (serieExistente != null) {
            serieExistente.setNumeroSerie(serie.getNumeroSerie());
            serieExistente.setEstado(serie.getEstado());
            serieExistente.setProducto(serie.getProducto());
            serieExistente.setUbicaciones(serie.getUbicaciones());

            return service.guardar(serieExistente);
        }

        return null;
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}