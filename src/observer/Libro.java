package observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Sujeto concreto que representa un libro en el sistema
 * @author Gianina Gaete
 * @version 1.0
 */
public class Libro implements SujetoInventario {
    private String codigo;
    private String titulo;
    private String estado;
    private List<ObservadorInventario> observadores;
    
    public Libro(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.estado = "DISPONIBLE";
        this.observadores = new ArrayList<>();
    }
    
    @Override
    public void agregarObservador(ObservadorInventario observador) {
        observadores.add(observador);
    }
    
    @Override
    public void eliminarObservador(ObservadorInventario observador) {
        observadores.remove(observador);
    }
    
    @Override
    public void notificarObservadores() {
        for (ObservadorInventario observador : observadores) {
            observador.actualizar(this.codigo, this.estado);
        }
    }
    
    public void prestar() {
        this.estado = "PRESTADO";
        System.out.println("Libro " + this.titulo + " cambiado a PRESTADO");
        notificarObservadores();
    }
    
    public void devolver() {
        this.estado = "DISPONIBLE";
        System.out.println("Libro " + this.titulo + " cambiado a DISPONIBLE");
        notificarObservadores();
    }
    
    // Getters si son necesarios
    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getEstado() { return estado; }
}