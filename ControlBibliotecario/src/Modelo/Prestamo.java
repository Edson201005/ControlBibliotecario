package Modelo;

import java.time.LocalDate;
import java.io.Serializable;

public class Prestamo implements Serializable {
	private static final long serialVersionUID = 1L;
    private int idLibro;
    private String persona;
    private LocalDate fechaPrestamo;
    private LocalDate fechaEntrega;
    private boolean devuelto;

    public Prestamo(int idLibro, String persona, int dias) {
        this.idLibro = idLibro;
        this.persona = persona;
        this.fechaPrestamo = LocalDate.now();
        this.fechaEntrega = fechaPrestamo.plusDays(dias);
        this.devuelto = false;
    }

    // Constructor para cargar desde la Base de Datos
    public Prestamo(int idLibro, String persona, LocalDate fechaPrestamo, LocalDate fechaEntrega, boolean devuelto) {
        this.idLibro = idLibro;
        this.persona = persona;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaEntrega = fechaEntrega;
        this.devuelto = devuelto;
    }


    public int getIdLibro() { return idLibro; }
    public String getPersona() { return persona; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public boolean isDevuelto() { return devuelto; }

    public void marcarDevuelto() {
        this.devuelto = true;
        this.fechaEntrega = LocalDate.now();
    }
    
    public String getEstado() {
        return devuelto ? "Devuelto" : "Prestado";
    }
    
    // Determina si el préstamo está atrasado
    public boolean estaVencido() {
        return !devuelto && LocalDate.now().isAfter(fechaEntrega);
    }

    // Determina si el préstamo fue devuelto tarde
    public boolean devueltoTarde() {
        return devuelto && fechaEntrega != null && fechaEntrega.isAfter(fechaEntrega);
    }
}
    
	
