package com.idat.almacen.controller;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.idat.almacen.model.Producto;
import com.idat.almacen.service.ProductoService;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // LISTAR TODOS
    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(productoService.listar());
    }
    
    // Endpoint para obtener el siguiente código antes de guardar en el formulario
    @GetMapping("/generar-codigo/{categoriaId}")
    public ResponseEntity<Map<String, String>> generarCodigo(@PathVariable Integer categoriaId) {
        String nuevoCodigo = productoService.generarCodigo(categoriaId);
        Map<String, String> response = new HashMap<>();
        response.put("codigo", nuevoCodigo);
        return ResponseEntity.ok(response);
    }

    // OBTENER POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable Integer id) {
        Producto producto = productoService.buscarPorId(id);
        if (producto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(producto);
    }

    // CREAR - El Service se encargará de validar/generar el código interno
    @PostMapping
    public ResponseEntity<Producto> guardar(@RequestBody Producto producto) {
        return ResponseEntity.ok(productoService.guardar(producto));
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Integer id, @RequestBody Producto producto) {
        Producto existente = productoService.buscarPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        producto.setId(id);
        return ResponseEntity.ok(productoService.guardar(producto));
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable Integer id) {
        productoService.eliminar(id);
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Producto eliminado correctamente");
        return ResponseEntity.ok(response);
    }
}