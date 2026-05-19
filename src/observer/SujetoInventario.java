package observer;

/**
 * Interfaz Sujeto para el patrón Observer
 * @author Gianina Gaete
 * @version 1.0
 */
public interface SujetoInventario {
    void agregarObservador(ObservadorInventario observador);
    void eliminarObservador(ObservadorInventario observador);
    void notificarObservadores();
}