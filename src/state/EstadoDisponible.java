package state;

/**
 * Estado concreto: Libro disponible para préstamo
 */
public class EstadoDisponible implements EstadoLibro {
    
    @Override
    public void prestar(LibroContexto libro) {
        System.out.println("✓ Libro prestado exitosamente");
        libro.setEstado(new EstadoPrestado());
    }
    
    @Override
    public void devolver(LibroContexto libro) {
        System.out.println("⚠ Aviso: El libro ya está disponible");
    }
    
    @Override
    public void reservar(LibroContexto libro) {
        System.out.println("✓ Libro reservado");
        libro.setEstado(new EstadoReservado());
    }
    
    @Override
    public String getNombreEstado() {
        return "DISPONIBLE";
    }
}