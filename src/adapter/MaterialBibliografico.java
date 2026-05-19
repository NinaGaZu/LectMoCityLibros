package adapter;

/**
 * Interfaz objetivo para el sistema de LectMoCity Libros
 * Define los métodos que deben implementar todos los tipos de material bibliográfico
 * @author Gianina Gaete
 * @version 1.0
 */
public interface MaterialBibliografico {
    String obtenerTitulo();
    String obtenerAutor();
    String getCodigo();
    boolean estaDisponible();
    void prestar();
    void devolver();
    String getCategoria();
}