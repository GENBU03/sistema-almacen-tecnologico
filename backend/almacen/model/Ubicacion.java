package com.idat.almacen.model;

import javax.persistence.*;

@Entity
@Table(name = "ubicaciones", schema = "almacen")
public class Ubicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ubicaciones")
    private Integer idUbicaciones;

    private String nombre;
    private String descripcion;
    private Integer estado;

    // Se eliminó la relación @OneToMany porque ya no existe 
    // el campo 'ubicacion' en la clase Producto.

    public Ubicacion() {
    }

    // Getters y Setters
    public Integer getIdUbicaciones() { 
        return idUbicaciones; 
    }
    
    public void setIdUbicaciones(Integer idUbicaciones) { 
        this.idUbicaciones = idUbicaciones; 
    }

    public String getNombre() { 
        return nombre; 
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public String getDescripcion() { 
        return descripcion; 
    }

    public void setDescripcion(String descripcion) { 
        this.descripcion = descripcion; 
    }

    public Integer getEstado() { 
        return estado; 
    }

    public void setEstado(Integer estado) { 
        this.estado = estado; 
    }
}