package modelo;

/**
 * Clase que representa un usuario de la biblioteca
 * @author Gianina Gaete
 * @version 1.0
 */
public class Usuario {
    private int id;
    private String nombre;
    private String email;
    private String telefono;
    private String tipoUsuario; // "ESTUDIANTE", "PROFESOR", "PERSONAL"
    private int librosPrestados;
    private static final int MAX_LIBROS = 5;
    
    // Constructor
    public Usuario(String nombre, String email, String telefono, String tipoUsuario) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.tipoUsuario = tipoUsuario;
        this.librosPrestados = 0;
    }
    
    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public String getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(String tipoUsuario) { this.tipoUsuario = tipoUsuario; }
    
    public int getLibrosPrestados() { return librosPrestados; }
    public void setLibrosPrestados(int librosPrestados) { this.librosPrestados = librosPrestados; }
    
    // Método para verificar si puede prestar más libros
    public boolean puedePrestar() {
        return this.librosPrestados < MAX_LIBROS;
    }
    
    // Método para incrementar préstamos
    public void incrementarPrestamo() {
        if (puedePrestar()) {
            this.librosPrestados++;
        }
    }
    
    // Método para decrementar préstamos
    public void decrementarPrestamo() {
        if (this.librosPrestados > 0) {
            this.librosPrestados--;
        }
    }
}