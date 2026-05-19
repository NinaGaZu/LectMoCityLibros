package observer;

/**
 * Interfaz Observer para el sistema de inventario de LectMoCity Libros
 * @author Gianina Gaete
 * @version 1.0
 */
public interface ObservadorInventario {
    void actualizar(String codigoLibro, String nuevoEstado);
}