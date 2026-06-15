package com.idat.almacen.model;

import javax.persistence.*;

@Entity
@Table(name = "roles")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_roles")
    private Integer idRoles;

    private String nombre;
    private Integer estado;
	public Integer getIdRoles() {
		return idRoles;
	}
	public void setIdRoles(Integer idRoles) {
		this.idRoles = idRoles;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Integer getEstado() {
		return estado;
	}
	public void setEstado(Integer estado) {
		this.estado = estado;
	}

    
   
}
