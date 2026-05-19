package state;

/**
 * Estado concreto: Libro prestado
 */
public class EstadoPrestado implements EstadoLibro {
    
    @Override
    public void prestar(LibroContexto libro) {
        System.out.println("✗ Error: Libro ya está prestado");
    }
    
    @Override
    public void devolver(LibroContexto libro) {
        System.out.println("✓ Libro devuelto exitosamente");
        libro.setEstado(new EstadoDisponible());
    }
    
    @Override
    public void reservar(LibroContexto libro) {
        System.out.println("✗ Error: No se puede reservar un libro prestado");
    }
    
    @Override
    public String getNombreEstado() {
        return "PRESTADO";
    }
}