package com.idat.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.idat.almacen.model.Movimiento;
import com.idat.almacen.service.MovimientoService;

@RestController
@RequestMapping("/api/movimientos")
@CrossOrigin(origins = "*")
public class MovimientoController {

    @Autowired
    private MovimientoService movimientoService;

    // LISTAR TODOS
    @GetMapping
    public List<Movimiento> listar() {
        return movimientoService.listar();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Movimiento buscar(@PathVariable Integer id) {
        return movimientoService.buscarPorId(id);
    }

    // CREAR
    @PostMapping
    public Movimiento registrar(@RequestBody Movimiento movimiento) {
        return movimientoService.registrarMovimiento(movimiento);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Movimiento actualizar(@PathVariable Integer id,
                                 @RequestBody Movimiento movimiento) {
        Movimiento existente = movimientoService.buscarPorId(id);
        existente.setTipo(movimiento.getTipo());
        existente.setFecha(movimiento.getFecha());
        existente.setMotivo(movimiento.getMotivo());
        existente.setProducto(movimiento.getProducto());
        existente.setUsuario(movimiento.getUsuario());
        return movimientoService.registrarMovimiento(existente);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        movimientoService.eliminar(id);
    }

    // LISTAR POR USUARIO
    @GetMapping("/usuario/{usuarioId}")
    public List<Movimiento> listarPorUsuario(@PathVariable Integer usuarioId) {
        return movimientoService.listarPorUsuario(usuarioId);
    }

    // LISTAR POR PRODUCTO
    @GetMapping("/producto/{productoId}")
    public List<Movimiento> listarPorProducto(@PathVariable Integer productoId) {
        return movimientoService.listarPorProducto(productoId);
    }
}
