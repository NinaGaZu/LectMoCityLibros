package state;

/**
 * Estado concreto: Libro reservado
 */
public class EstadoReservado implements EstadoLibro {
    
    @Override
    public void prestar(LibroContexto libro) {
        System.out.println("✗ Error: Libro reservado, no disponible para préstamo general");
    }
    
    @Override
    public void devolver(LibroContexto libro) {
        System.out.println("⚠ Aviso: Libro reservado no puede ser devuelto");
    }
    
    @Override
    public void reservar(LibroContexto libro) {
        System.out.println("⚠ Aviso: Libro ya está reservado");
    }
    
    @Override
    public String getNombreEstado() {
        return "RESERVADO";
    }
}