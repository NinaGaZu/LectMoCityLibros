package state;

/**
 * Interfaz que define los comportamientos de los estados de un libro
 * @author Gianina Gaete
 */
public interface EstadoLibro {
    void prestar(LibroContexto libro);
    void devolver(LibroContexto libro);
    void reservar(LibroContexto libro);
    String getNombreEstado();
}