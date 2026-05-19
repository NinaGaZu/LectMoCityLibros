package modelo;

/**
 * Clase que representa un libro en el sistema de la biblioteca
 * @author Gianina Gaete
 * @version 1.0
 */
public class Libro {
    // Atributos privados - Encapsulamiento
    private int id;
    private String titulo;
    private String autor;
    private String categoria;
    private int anoPublicacion;
    private int ejemplaresTotales;
    private int ejemplaresDisponibles;
    private String estado; // "DISPONIBLE" o "PRESTADO"
    private String isbn;
    
    // Constructor principal
    public Libro(String titulo, String autor, String categoria, 
                int anoPublicacion, int ejemplaresTotales, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.anoPublicacion = anoPublicacion;
        this.ejemplaresTotales = ejemplaresTotales;
        this.ejemplaresDisponibles = ejemplaresTotales;
        this.estado = "DISPONIBLE";
        this.isbn = isbn;
    }
    
    // Constructor secundario con ID
    public Libro(int id, String titulo, String autor, String categoria, 
                int anoPublicacion, int ejemplaresTotales, 
                int ejemplaresDisponibles, String estado, String isbn) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.anoPublicacion = anoPublicacion;
        this.ejemplaresTotales = ejemplaresTotales;
        this.ejemplaresDisponibles = ejemplaresDisponibles;
        this.estado = estado;
        this.isbn = isbn;
    }
    
    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    
    public int getAnoPublicacion() { return anoPublicacion; }
    public void setAnoPublicacion(int anoPublicacion) { this.anoPublicacion = anoPublicacion; }
    
    public int getEjemplaresTotales() { return ejemplaresTotales; }
    public void setEjemplaresTotales(int ejemplaresTotales) { this.ejemplaresTotales = ejemplaresTotales; }
    
    public int getEjemplaresDisponibles() { return ejemplaresDisponibles; }
    public void setEjemplaresDisponibles(int ejemplaresDisponibles) { this.ejemplaresDisponibles = ejemplaresDisponibles; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    // Método para verificar disponibilidad
    public boolean estaDisponible() {
        return this.ejemplaresDisponibles > 0;
    }
    
    // Método para registrar préstamo - Opera con aritmética
    public boolean registrarPrestamo() {
        if (this.estaDisponible()) {
            // Operación aritmética de resta
            this.ejemplaresDisponibles = this.ejemplaresDisponibles - 1;
            
            // Estructura condicional para actualizar estado
            if (this.ejemplaresDisponibles == 0) {
                this.estado = "PRESTADO";
            }
            return true;
        }
        return false;
    }
    
    // Método para registrar devolución - Opera con aritmética
    public void registrarDevolucion() {
        if (this.ejemplaresDisponibles < this.ejemplaresTotales) {
            // Operación aritmética de suma
            this.ejemplaresDisponibles = this.ejemplaresDisponibles + 1;
            this.estado = "DISPONIBLE";
        }
    }
    
    // Método para mostrar información completa
    public void mostrarInformacion() {
        System.out.println("=== INFORMACIÓN DEL LIBRO ===");
        System.out.println("ID: " + this.id);
        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Categoría: " + this.categoria);
        System.out.println("Año: " + this.anoPublicacion);
        System.out.println("ISBN: " + this.isbn);
        System.out.println("Disponibles: " + this.ejemplaresDisponibles + " / " + this.ejemplaresTotales);
        System.out.println("Estado: " + this.estado);
        System.out.println("=============================");
    }
    
    @Override
    public String toString() {
        return this.titulo + " - " + this.autor + " (Disponibles: " + this.ejemplaresDisponibles + ")";
    }
}