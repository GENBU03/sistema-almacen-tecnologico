package com.idat.almacen.service.impl;

import java.util.List;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.idat.almacen.model.Movimiento;
import com.idat.almacen.repository.MovimientoRepository;
import com.idat.almacen.service.MovimientoService;

@Service
public class MovimientoServiceImpl implements MovimientoService {

    @Autowired
    private MovimientoRepository movimientoRepository;

    @Override
    public List<Movimiento> listar() {
        return movimientoRepository.findAll();
    }

    @Override
    public Movimiento registrarMovimiento(Movimiento movimiento) {
        if (movimiento.getFecha() == null) {
            movimiento.setFecha(LocalDateTime.now());
        }
        return movimientoRepository.save(movimiento);
    }

    @Override
    public Movimiento buscarPorId(Integer id) {
        return movimientoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movimiento no encontrado"));
    }

    @Override
    public void eliminar(Integer id) {
        movimientoRepository.deleteById(id);
    }

    @Override
    public List<Movimiento> listarPorUsuario(Integer usuarioId) {
        return movimientoRepository.findByUsuarioIdUsuarios(usuarioId);
    }

    @Override
    public List<Movimiento> listarPorProducto(Integer productoId) {
        return movimientoRepository.findByProductoId(productoId);
    }
    
}
