package com.idat.almacen.model;

import javax.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "categorias", schema = "almacen")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categorias")
    private Integer idCategorias;

    private String nombre;
    private String prefijo;
    private Integer estado;

    // Relación inversa: Una categoría tiene muchos productos
    // Usamos @JsonIgnore para evitar bucles infinitos al convertir a JSON
    @OneToMany(mappedBy = "categoria")
    @JsonIgnore
    private List<Producto> productos;

    // Constructor vacío (obligatorio para JPA)
    public Categoria() {
    }

    // Getters y Setters
    public Integer getIdCategorias() { 
        return idCategorias; 
    }
    
    public void setIdCategorias(Integer idCategorias) { 
        this.idCategorias = idCategorias; 
    }

    public String getNombre() { 
        return nombre; 
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public String getPrefijo() { 
        return prefijo; 
    }

    public void setPrefijo(String prefijo) { 
        this.prefijo = prefijo; 
    }

    public Integer getEstado() { 
        return estado; 
    }

    public void setEstado(Integer estado) { 
        this.estado = estado; 
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
}