package com.idat.almacen.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimientos")
public class Movimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_movimientos")
    private Integer idMovimientos;

    private String tipo;
    private Integer cantidad;
    private LocalDateTime fecha;
    private String motivo;

    @ManyToOne
    @JoinColumn(name = "id_productos")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "id_usuarios")
    private Usuario usuario;

	public Integer getIdMovimientos() {
		return idMovimientos;
	}

	public void setIdMovimientos(Integer idMovimientos) {
		this.idMovimientos = idMovimientos;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

   
}
