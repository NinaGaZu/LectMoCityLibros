package observer;

/**
 * Clase principal para probar el patrón Observer
 * @author Gianina Gaete
 * @version 1.0
 */
public class PruebaObserver {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA BIBLIOTECA - PATRÓN OBSERVER     ║");
        System.out.println("║   Programación Orientada a Objetos         ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        // Paso 1: Crear el sujeto (Libro)
        System.out.println("1. Creando libro...");
        Libro libro1 = new Libro("L001", "Introducción a Java");
        
        // Paso 2: Crear los observadores
        System.out.println("2. Creando observadores...");
        InterfazUsuario interfaz = new InterfazUsuario();
        SistemaNotificaciones notificaciones = new SistemaNotificaciones();
        
        // Paso 3: Registrar observadores en el sujeto
        System.out.println("3. Registrando observadores en el libro...\n");
        libro1.agregarObservador(interfaz);
        libro1.agregarObservador(notificaciones);
        
        System.out.println("=== ESTADO INICIAL ===");
        System.out.println("Libro: " + libro1.getTitulo());
        System.out.println("Estado: " + libro1.getEstado());
        System.out.println();
        
        // Paso 4: Realizar préstamo (cambia estado a PRESTADO)
        System.out.println("=== REALIZANDO PRÉSTAMO ===");
        libro1.prestar();
        System.out.println();
        
        // Paso 5: Realizar devolución (cambia estado a DISPONIBLE)
        System.out.println("=== REALIZANDO DEVOLUCIÓN ===");
        libro1.devolver();
        System.out.println();
        
        // Paso 6: Demostrar con otro libro
        System.out.println("=== PRUEBA CON OTRO LIBRO ===");
        Libro libro2 = new Libro("L002", "Bases de Datos SQL");
        
        // Solo agregar un observador
        libro2.agregarObservador(interfaz);
        
        System.out.println("\nLibro 2 solo tiene registrado la interfaz de usuario");
        System.out.println("Realizando préstamo...");
        libro2.prestar();
        System.out.println();
        
        System.out.println("✓ Patrón Observer ejecutado exitosamente");
        System.out.println("\nObserva cómo los observadores fueron notificados automáticamente");
        System.out.println("cuando el estado del libro cambió.");
    }
}