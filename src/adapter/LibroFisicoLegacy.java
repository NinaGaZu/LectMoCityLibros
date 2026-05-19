package adapter;

/**
 * Clase Adaptee: Representa el sistema legacy de libros físicos de LectMoCity Libros
 * Esta clase tiene una interfaz incompatible con el nuevo sistema
 * @author Gianina Gaete
 * @version 1.0
 */
public class LibroFisicoLegacy {
    // Atributos del sistema legacy
    private String tituloLibro;
    private String nombreAutor;
    private String codigoLegacy;
    private int numeroCopias;
    private String categoriaLegacy;
    
    // Constructor del sistema legacy
    public LibroFisicoLegacy(String tituloLibro, String nombreAutor, 
                            String codigoLegacy, int numeroCopias, String categoriaLegacy) {
        this.tituloLibro = tituloLibro;
        this.nombreAutor = nombreAutor;
        this.codigoLegacy = codigoLegacy;
        this.numeroCopias = numeroCopias;
        this.categoriaLegacy = categoriaLegacy;
    }
    
    // Métodos del sistema legacy (nombres diferentes a la interfaz nueva)
    public String obtenerTituloLibro() {
        return tituloLibro;
    }
    
    public String obtenerNombreAutor() {
        return nombreAutor;
    }
    
    public String obtenerCodigoLegacy() {
        return codigoLegacy;
    }
    
    public int obtenerNumeroCopias() {
        return numeroCopias;
    }
    
    public String obtenerCategoriaLegacy() {
        return categoriaLegacy;
    }
    
    public void disminuirCopias() {
        if (this.numeroCopias > 0) {
            this.numeroCopias--;
        }
    }
    
    public void aumentarCopias() {
        this.numeroCopias++;
    }
    
    public boolean hayDisponibilidad() {
        return this.numeroCopias > 0;
    }
}