package adapter;

/**
 * Adapter: Adapta LibroFisicoLegacy a la interfaz MaterialBibliografico
 * Permite que el sistema legacy de LectMoCity Libros funcione con la nueva arquitectura
 * @author Gianina Gaete
 * @version 1.0
 */
public class LibroFisicoAdapter implements MaterialBibliografico {
    
    // Referencia al objeto legacy que se va a adaptar
    private LibroFisicoLegacy libroLegacy;
    
    // Constructor del Adapter
    public LibroFisicoAdapter(LibroFisicoLegacy libroLegacy) {
        this.libroLegacy = libroLegacy;
    }
    
    // Implementación de los métodos de la interfaz MaterialBibliografico
    
    @Override
    public String obtenerTitulo() {
        // Adapta: getTituloLibro() → obtenerTitulo()
        return libroLegacy.obtenerTituloLibro();
    }
    
    @Override
    public String obtenerAutor() {
        // Adapta: getNombreAutor() → obtenerAutor()
        return libroLegacy.obtenerNombreAutor();
    }
    
    @Override
    public String getCodigo() {
        // Adapta: getCodigoLegacy() → getCodigo()
        return libroLegacy.obtenerCodigoLegacy();
    }
    
    @Override
    public boolean estaDisponible() {
        // Adapta: hayDisponibilidad() → estaDisponible()
        return libroLegacy.hayDisponibilidad();
    }
    
    @Override
    public void prestar() {
        // Adapta: disminuirCopias() → prestar()
        if (estaDisponible()) {
            libroLegacy.disminuirCopias();
            System.out.println("✓ Préstamo registrado: " + obtenerTitulo());
        } else {
            System.out.println("✗ No hay copias disponibles: " + obtenerTitulo());
        }
    }
    
    @Override
    public void devolver() {
        // Adapta: aumentarCopias() → devolver()
        libroLegacy.aumentarCopias();
        System.out.println("✓ Devolución registrada: " + obtenerTitulo());
    }
    
    @Override
    public String getCategoria() {
        // Adapta: getCategoriaLegacy() → getCategoria()
        return libroLegacy.obtenerCategoriaLegacy();
    }
    
    // Método adicional para mostrar información del libro adaptado
    public void mostrarInformacion() {
        System.out.println("=== LECTMOCITY LIBROS ===");
        System.out.println("Código: " + getCodigo());
        System.out.println("Título: " + obtenerTitulo());
        System.out.println("Autor: " + obtenerAutor());
        System.out.println("Categoría: " + getCategoria());
        System.out.println("Disponibles: " + libroLegacy.obtenerNumeroCopias());
        System.out.println("Estado: " + (estaDisponible() ? "Disponible" : "Agotado"));
        System.out.println("=========================");
    }
}