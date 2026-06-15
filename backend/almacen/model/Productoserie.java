package com.idat.almacen.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "productos_series", schema = "almacen") // Especificamos el esquema 'almacen'
public class Productoserie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_serie")
    private Integer idSerie;

    @Column(name = "numero_serie", unique = true, nullable = false)
    private String numeroSerie;

    @CreationTimestamp
    @Column(name = "fecha_registro", updatable = false)
    private LocalDateTime fechaRegistro;

    private String estado;

    @ManyToOne
    @JoinColumn(name = "id_productos")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "id_ubicaciones")
    private Ubicacion ubicaciones;

    // Constructor vacío obligatorio para JPA
    public Productoserie() {
    }

    // ======================
    // GETTERS Y SETTERS
    // ======================

    public Integer getIdSerie() {
        return idSerie;
    }

    public void setIdSerie(Integer idSerie) {
        this.idSerie = idSerie;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Ubicacion getUbicaciones() {
        return ubicaciones;
    }

    public void setUbicaciones(Ubicacion ubicaciones) {
        this.ubicaciones = ubicaciones;
    }
}