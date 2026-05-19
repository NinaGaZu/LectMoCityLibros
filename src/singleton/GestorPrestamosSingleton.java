package singleton;

import java.util.ArrayList;
import java.util.List;
import modelo.Prestamo;

/**
 * Singleton para el Gestor de Préstamos de la Biblioteca
 * Garantiza una única instancia en todo el sistema
 * @author Gianina Gaete
 * @version 1.0
 */
public class GestorPrestamosSingleton {
    
    // Instancia única (Singleton)
    private static GestorPrestamosSingleton instancia;
    
    // Lista de préstamos activos
    private List<Prestamo> prestamosActivos;
    
    // Conexión única a base de datos (también Singleton)
    private ConexionBD conexionBD;
    
    // Constructor privado - evita instanciación externa
    private GestorPrestamosSingleton() {
        this.prestamosActivos = new ArrayList<>();
        this.conexionBD = ConexionBD.getInstancia();
        System.out.println("✓ Singleton GestorPrestamos inicializado");
    }
    
    // Método estático para obtener la instancia única
    public static GestorPrestamosSingleton getInstancia() {
        if (instancia == null) {
            synchronized (GestorPrestamosSingleton.class) {
                if (instancia == null) {
                    instancia = new GestorPrestamosSingleton();
                }
            }
        }
        return instancia;
    }
    
    // Método para registrar préstamo
    public boolean registrarPrestamo(String idUsuario, String idLibro) {
        // Verificar que el libro no esté ya prestado
        for (Prestamo prestamo : prestamosActivos) {
            if (prestamo.getIdLibro().equals(idLibro) && !prestamo.isDevuelto()) {
                System.out.println("✗ Libro ya prestado");
                return false;
            }
        }
        
        // Registrar nuevo préstamo
        Prestamo nuevoPrestamo = new Prestamo(idUsuario, idLibro);
        prestamosActivos.add(nuevoPrestamo);
        
        System.out.println("✓ Préstamo registrado: " + idLibro);
        return true;
    }
    
    // Método para registrar devolución
    public boolean registrarDevolucion(String idLibro) {
        for (Prestamo prestamo : prestamosActivos) {
            if (prestamo.getIdLibro().equals(idLibro) && !prestamo.isDevuelto()) {
                prestamo.setDevuelto(true);
                prestamo.setFechaDevolucion(java.time.LocalDate.now());
                System.out.println("✓ Devolución registrada: " + idLibro);
                return true;
            }
        }
        System.out.println("✗ Préstamo no encontrado");
        return false;
    }
    
    // Método para obtener préstamos activos de un usuario
    public List<Prestamo> obtenerPrestamosUsuario(String idUsuario) {
        List<Prestamo> prestamosUsuario = new ArrayList<>();
        for (Prestamo prestamo : prestamosActivos) {
            if (prestamo.getIdUsuario().equals(idUsuario) && !prestamo.isDevuelto()) {
                prestamosUsuario.add(prestamo);
            }
        }
        return prestamosUsuario;
    }
    
    // Método para verificar límite de préstamos
    public boolean puedePrestar(String idUsuario, int limiteMaximo) {
        int prestamosActuales = obtenerPrestamosUsuario(idUsuario).size();
        return prestamosActuales < limiteMaximo;
    }
    
    // Método para obtener estadísticas
    public int getTotalPrestamosActivos() {
        int contador = 0;
        for (Prestamo prestamo : prestamosActivos) {
            if (!prestamo.isDevuelto()) {
                contador++;
            }
        }
        return contador;
    }
}