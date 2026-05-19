package state;

/**
 * Contexto del patrón State: Representa el libro cuyo estado cambia
 * @author Gianina Gaete
 */
public class LibroContexto {
    
    private EstadoLibro estado;
    private String titulo;
    private String codigo;
    
    /**
     * Constructor: Inicializa el libro en estado DISPONIBLE
     */
    public LibroContexto(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.estado = new EstadoDisponible(); // Estado inicial
        System.out.println("Libro '" + titulo + "' creado - Estado: " + estado.getNombreEstado());
    }
    
    /**
     * Cambia el estado actual del libro
     */
    public void setEstado(EstadoLibro nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("→ Estado cambiado a: " + nuevoEstado.getNombreEstado());
    }
    
    /**
     * Delega la operación de préstamo al estado actual
     */
    public void prestar() {
        System.out.println("\n[Solicitando préstamo para: " + titulo + "]");
        estado.prestar(this);
    }
    
    /**
     * Delega la operación de devolución al estado actual
     */
    public void devolver() {
        System.out.println("\n[Solicitando devolución para: " + titulo + "]");
        estado.devolver(this);
    }
    
    /**
     * Delega la operación de reserva al estado actual
     */
    public void reservar() {
        System.out.println("\n[Solicitando reserva para: " + titulo + "]");
        estado.reservar(this);
    }
    
    /**
     * Muestra el estado actual del libro
     */
    public void mostrarEstado() {
        System.out.println("📚 Libro: " + titulo + " | Código: " + codigo);
        System.out.println("📊 Estado actual: " + estado.getNombreEstado());
        System.out.println("─────────────────────────────────");
    }
    
    // Getters
    public String getTitulo() { return titulo; }
    public String getCodigo() { return codigo; }
    public String getEstadoActual() { return estado.getNombreEstado(); }
}