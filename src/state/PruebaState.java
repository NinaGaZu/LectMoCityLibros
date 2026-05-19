package state;

/**
 * Clase principal para probar el patrón State
 */
public class PruebaState {
    
    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════");
        System.out.println("   DEMOSTRACIÓN: PATRÓN STATE");
        System.out.println("   Sistema Biblioteca LectMoCity");
        System.out.println("═══════════════════════════════════════\n");
        
        // Crear un libro (estado inicial: DISPONIBLE)
        LibroContexto libro1 = new LibroContexto("L001", "Introducción a Java");
        libro1.mostrarEstado();
        
        // Préstamo exitoso (DISPONIBLE → PRESTADO)
        libro1.prestar();
        libro1.mostrarEstado();
        
        // Intentar prestar nuevamente (debe fallar)
        libro1.prestar();
        
        // Devolución exitosa (PRESTADO → DISPONIBLE)
        libro1.devolver();
        libro1.mostrarEstado();
        
        // Reserva (DISPONIBLE → RESERVADO)
        libro1.reservar();
        libro1.mostrarEstado();
        
        System.out.println("\n✓ Patrón State demostrado correctamente");
    }
}