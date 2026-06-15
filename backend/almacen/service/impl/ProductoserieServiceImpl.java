package com.idat.almacen.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.idat.almacen.model.Productoserie;
import com.idat.almacen.repository.ProductoserieRepository;
import com.idat.almacen.service.ProductoserieService;

@Service
public class ProductoserieServiceImpl implements ProductoserieService {

    @Autowired
    private ProductoserieRepository repository;

    @Override
    public List<Productoserie> listar() {
        return repository.findAll();
    }

    @Override
    public Productoserie guardar(Productoserie serie) {
        return repository.save(serie);
    }

    @Override
    public Productoserie buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}