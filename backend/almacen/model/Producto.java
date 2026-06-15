package com.idat.almacen.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "productos", schema = "almacen")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_productos")
    private Integer id;

    private String codigo;
    private String nombre;
    private String marca;
    private String modelo;

    @Column(name = "maneja_serie")
    private Integer manejaSerie; 

    @ManyToOne
    @JoinColumn(name = "id_categorias")
    private Categoria categoria;


    @Column(name = "fecha_ingreso")
    private LocalDate fechaIngreso;

    private Integer stock;
    private Integer estado;

    // ======================
    // CONSTRUCTOR
    // ======================
    public Producto() {
    }

    // ======================
    // GETTERS Y SETTERS
    // ======================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getManejaSerie() {
        return manejaSerie;
    }
    
    public void setManejaSerie(Integer manejaSerie) {
        this.manejaSerie = manejaSerie;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Integer getEstado() {
        return estado;
    }
    
    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    public Integer getStock() {
        return stock;
    }
     
    public void setStock(Integer stock) {
         this.stock = stock;
    }
}