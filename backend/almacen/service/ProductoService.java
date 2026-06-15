package com.idat.almacen.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.idat.almacen.model.Producto;
import com.idat.almacen.model.Categoria;
import com.idat.almacen.repository.ProductoRepository;
import com.idat.almacen.repository.CategoriaRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public String generarCodigo(Integer categoriaId) {
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        String prefijo = categoria.getPrefijo();
        String ultimoCodigo = productoRepository.obtenerUltimoCodigoPorCategoria(categoriaId);

        int siguienteNumero = 1;

        // Validamos que el código tenga el formato correcto antes de hacer el split
        if (ultimoCodigo != null && ultimoCodigo.contains("-")) {
            try {
                String numeroStr = ultimoCodigo.split("-")[1];
                siguienteNumero = Integer.parseInt(numeroStr) + 1;
            } catch (NumberFormatException e) {
                siguienteNumero = 1;
            }
        }

        return prefijo + "-" + String.format("%03d", siguienteNumero);
    }

    @Transactional
    public Producto guardar(Producto producto) {
        // IMPORTANTE: Solo generamos código si el producto es NUEVO (id null)
        // o si no tiene un código asignado aún.
        if (producto.getId() == null) {
            if (producto.getCategoria() == null || producto.getCategoria().getIdCategorias() == null) {
                throw new RuntimeException("La categoría es obligatoria para generar el código.");
            }
            String codigoGenerado = generarCodigo(producto.getCategoria().getIdCategorias());
            producto.setCodigo(codigoGenerado);
        }
        
        return productoRepository.save(producto);
    }

    public Producto buscarPorId(Integer id) {
        return productoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        productoRepository.deleteById(id);
    }
}