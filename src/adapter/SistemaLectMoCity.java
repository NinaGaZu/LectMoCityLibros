package adapter;

/**
 * Clase principal para probar el patrón Adapter en LectMoCity Libros
 * @author Gianina Gaete
 * @version 1.0
 */
public class SistemaLectMoCity {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║   LECTMOCITY LIBROS - SISTEMA ADAPTER      ║");
        System.out.println("║   Programación Orientada a Objetos         ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        // Crear libros del sistema legacy
        LibroFisicoLegacy legacy1 = new LibroFisicoLegacy(
            "Introducción a Java", 
            "Carlos Sánchez", 
            "LEG-001", 
            5, 
            "Tecnología"
        );
        
        LibroFisicoLegacy legacy2 = new LibroFisicoLegacy(
            "Programación Orientada a Objetos", 
            "María González", 
            "LEG-002", 
            3, 
            "Tecnología"
        );
        
        // Adaptar los libros legacy a la nueva interfaz
        MaterialBibliografico libro1 = new LibroFisicoAdapter(legacy1);
        MaterialBibliografico libro2 = new LibroFisicoAdapter(legacy2);
        
        // Mostrar información de los libros adaptados
        System.out.println("--- Catálogo de LectMoCity Libros ---\n");
        ((LibroFisicoAdapter) libro1).mostrarInformacion();
        System.out.println();
        ((LibroFisicoAdapter) libro2).mostrarInformacion();
        
        // Simular operaciones de préstamo y devolución
        System.out.println("\n--- Operaciones de Préstamo ---\n");
        
        // Préstamo del libro 1
        libro1.prestar();
        ((LibroFisicoAdapter) libro1).mostrarInformacion();
        
        // Préstamo del libro 2 (múltiples veces para probar stock)
        System.out.println();
        libro2.prestar();
        libro2.prestar();
        libro2.prestar(); // Este debería mostrar "Agotado"
        ((LibroFisicoAdapter) libro2).mostrarInformacion();
        
        // Simular devolución
        System.out.println("\n--- Operación de Devolución ---\n");
        libro2.devolver();
        ((LibroFisicoAdapter) libro2).mostrarInformacion();
        
        // Demostrar polimorfismo: tratar todos los materiales como MaterialBibliografico
        System.out.println("\n--- Búsqueda por Categoría ---\n");
        MaterialBibliografico[] catalogo = {libro1, libro2};
        
        for (MaterialBibliografico material : catalogo) {
            if (material.getCategoria().equals("Tecnología")) {
                System.out.println("✓ Encontrado: " + material.obtenerTitulo() + 
                                 " - Autor: " + material.obtenerAutor());
            }
        }
        
        System.out.println("\n✓ Sistema LectMoCity Libros funcionando correctamente");
    }
}