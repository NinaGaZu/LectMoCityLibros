package modelo;

import java.time.LocalDate;

/**
 * Clase que representa un préstamo de libro
 * @author Gianina Gaete
 * @version 1.0
 */
public class Prestamo {
    private int id;
    private String idUsuario;
    private String idLibro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean devuelto;
    
    // Constructor
    public Prestamo(String idUsuario, String idLibro) {
        this.idUsuario = idUsuario;
        this.idLibro = idLibro;
        this.fechaPrestamo = LocalDate.now();
        this.devuelto = false;
    }
    
    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }
    
    public String getIdLibro() { return idLibro; }
    public void setIdLibro(String idLibro) { this.idLibro = idLibro; }
    
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDate fecha) { this.fechaPrestamo = fecha; }
    
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDate fecha) { this.fechaDevolucion = fecha; }
    
    public boolean isDevuelto() { return devuelto; }
    public void setDevuelto(boolean devuelto) { this.devuelto = devuelto; }
    
    // Método para verificar si está vencido
    public boolean estaVencido() {
        LocalDate fechaLimite = fechaPrestamo.plusDays(15); // 15 días de préstamo
        return LocalDate.now().isAfter(fechaLimite) && !devuelto;
    }
}