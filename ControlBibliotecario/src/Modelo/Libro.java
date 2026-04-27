package Modelo;

import java.io.Serializable;

public class Libro implements Serializable {
	private static final long serialVersionUID = 1L;
	private int id;
	private String titulo;
	private String autor;
	private String categoria;
	private int stock;
	private boolean disponibilidad;

	public Libro(int id, String titulo, String autor, String categoria, int stock, boolean disponibilidad) {
	    this.id = id;
	    this.titulo = titulo;
	    this.autor = autor;
	    this.categoria = categoria;
	    this.disponibilidad = disponibilidad; 
	    this.stock = stock;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	
	public int getStock() { return stock; }
	public void setStock(int stock) { this.stock = stock; }

	public boolean isdisponibilidad() {
		return disponibilidad;
	}

	public void setdisponibilidad(boolean disponibilidad) {
		this.disponibilidad = disponibilidad;
	}

	public void disminuirStock() {
	    if (stock > 0) {
	        stock--;
	    }
	}

	public void aumentarStock() {
	    stock++;
	}
	@Override
	public String toString() {
		return "Libro [titulo=" + titulo + ", autor=" + autor + "]";
	}
}
