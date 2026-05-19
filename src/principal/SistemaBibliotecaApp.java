package principal;

import java.util.List;
import java.util.Scanner;
import dao.LibroDAO;
import modelo.Libro;
import singleton.ConexionBD;
import singleton.GestorPrestamosSingleton;
import util.Validaciones;

/**
 * Clase principal del sistema de gestión bibliotecaria
 * Implementa el patrón Singleton para conexión y gestión de préstamos
 * @author Gianina Gaete
 * @version 1.0
 */
public class SistemaBibliotecaApp {
    
    private static ConexionBD conexionBD;
    private static LibroDAO libroDAO;
    private static Scanner scanner;
    private static GestorPrestamosSingleton gestorPrestamos;
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN BIBLIOTECA LectMoCity        ║");
        System.out.println("║   Programación Orientada a Objetos - Semana 8     ║");
        System.out.println("║   Patrones de Diseño: Singleton                   ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println();
        
        // Inicializar componentes Singleton
        scanner = new Scanner(System.in);
        conexionBD = ConexionBD.getInstancia(); // Singleton
        gestorPrestamos = GestorPrestamosSingleton.getInstancia(); // Singleton
        
        // Verificar conexión
        if (conexionBD.hayConexion()) {
            libroDAO = new LibroDAO();
            System.out.println("✓ Sistema conectado a la base de datos correctamente");
        } else {
            System.out.println("⚠ Sistema en modo limitado (sin conexión BD)");
            libroDAO = null;
        }
        
        System.out.println();
        
        // Menú principal interactivo
        boolean continuar = true;
        
        while (continuar) {
            mostrarMenuPrincipal();
            int opcion = leerEntero("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    registrarLibro();
                    break;
                case 2:
                    listarLibros();
                    break;
                case 3:
                    registrarPrestamo();
                    break;
                case 4:
                    registrarDevolucion();
                    break;
                case 5:
                    mostrarEstadisticas();
                    break;
                case 6:
                    continuar = false;
                    System.out.println("\n¡Gracias por usar el sistema LectMoCity Libros!");
                    break;
                default:
                    System.out.println("\n✗ Opción inválida. Intente nuevamente.");
            }
            
            System.out.println();
        }
        
        // Cerrar conexión Singleton
        if (conexionBD != null) {
            conexionBD.cerrarConexion();
        }
        
        scanner.close();
    }
    
    private static void mostrarMenuPrincipal() {
        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("                    MENÚ PRINCIPAL                  ");
        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("  1. Registrar nuevo libro");
        System.out.println("  2. Listar todos los libros");
        System.out.println("  3. Registrar préstamo");
        System.out.println("  4. Registrar devolución");
        System.out.println("  5. Mostrar estadísticas (Singleton)");
        System.out.println("  6. Salir del sistema");
        System.out.println("═══════════════════════════════════════════════════");
    }
    
    private static void registrarLibro() {
        System.out.println("\n┌─────────────────────────────────────────────────┐");
        System.out.println("│          REGISTRAR NUEVO LIBRO                  │");
        System.out.println("└─────────────────────────────────────────────────┘");
        
        String titulo = leerTexto("Título: ");
        if (!Validaciones.campoNoVacio(titulo)) {
            System.out.println("✗ Error: El título es obligatorio");
            return;
        }
        
        String autor = leerTexto("Autor: ");
        String categoria = leerTexto("Categoría: ");
        int anoPublicacion = leerEntero("Año de publicación: ");
        int ejemplares = leerEntero("Número de ejemplares: ");
        String isbn = leerTexto("ISBN: ");
        
        Libro libro = new Libro(titulo, autor, categoria, anoPublicacion, ejemplares, isbn);
        
        if (libroDAO != null) {
            boolean exito = libroDAO.registrarLibro(libro);
            if (exito) {
                System.out.println("\n✓ Libro registrado exitosamente en la base de datos");
            } else {
                System.out.println("\n✗ Error al registrar el libro");
            }
        } else {
            System.out.println("\n⚠ Libro registrado solo en memoria (sin conexión BD)");
        }
        
        libro.mostrarInformacion();
    }
    
    private static void listarLibros() {
        System.out.println("\n┌─────────────────────────────────────────────────┐");
        System.out.println("│           LISTADO COMPLETO DE LIBROS            │");
        System.out.println("└─────────────────────────────────────────────────┘");
        
        if (libroDAO != null) {
            List<Libro> libros = libroDAO.obtenerTodosLosLibros();
            
            if (libros.isEmpty()) {
                System.out.println("No hay libros registrados en la base de datos");
            } else {
                System.out.println("\nTotal de libros: " + libros.size());
                System.out.println();
                
                for (Libro libro : libros) {
                    libro.mostrarInformacion();
                }
            }
        } else {
            System.out.println("⚠ No hay conexión a la base de datos");
        }
    }
    
    private static void registrarPrestamo() {
        System.out.println("\n┌─────────────────────────────────────────────────┐");
        System.out.println("│              REGISTRAR PRÉSTAMO                 │");
        System.out.println("└─────────────────────────────────────────────────┘");
        
        int idLibro = leerEntero("Ingrese el ID del libro: ");
        String idUsuario = leerTexto("Ingrese el ID del usuario: ");
        
        // Verificar usando Singleton
        if (gestorPrestamos.puedePrestar(idUsuario, 5)) {
            boolean exito = gestorPrestamos.registrarPrestamo(idUsuario, String.valueOf(idLibro));
            
            if (exito) {
                System.out.println("\n✓ Préstamo registrado exitosamente");
                if (libroDAO != null) {
                    libroDAO.registrarPrestamo(idLibro);
                }
            } else {
                System.out.println("\n✗ No se pudo registrar el préstamo");
            }
        } else {
            System.out.println("\n✗ Usuario alcanzó el límite de préstamos (5 libros)");
        }
    }
    
    private static void registrarDevolucion() {
        System.out.println("\n┌─────────────────────────────────────────────────┐");
        System.out.println("│              REGISTRAR DEVOLUCIÓN               │");
        System.out.println("└─────────────────────────────────────────────────┘");
        
        int idLibro = leerEntero("Ingrese el ID del libro: ");
        
        boolean exito = gestorPrestamos.registrarDevolucion(String.valueOf(idLibro));
        
        if (exito) {
            System.out.println("\n✓ Devolución registrada exitosamente");
            if (libroDAO != null) {
                libroDAO.registrarDevolucion(idLibro);
            }
        } else {
            System.out.println("\n✗ No se pudo registrar la devolución");
        }
    }
    
    private static void mostrarEstadisticas() {
        System.out.println("\n┌─────────────────────────────────────────────────┐");
        System.out.println("│        ESTADÍSTICAS DEL SISTEMA (Singleton)     │");
        System.out.println("└─────────────────────────────────────────────────┘");
        
        System.out.println("\nTotal de préstamos activos: " + gestorPrestamos.getTotalPrestamosActivos());
        System.out.println("Conexión BD activa: " + conexionBD.hayConexion());
        
        // Verificar que es la misma instancia Singleton
        ConexionBD conexion2 = ConexionBD.getInstancia();
        System.out.println("¿Misma instancia Singleton? " + (conexionBD == conexion2));
    }
    
    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }
    
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("✗ Error: Debe ingresar un número válido");
            return 0;
        }
    }
}