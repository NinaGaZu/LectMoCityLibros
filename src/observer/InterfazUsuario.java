package observer;

/**
 * Observador concreto: Actualiza la interfaz gráfica cuando cambia el estado del libro
 * @author Gianina Gaete
 * @version 1.0
 */
public class InterfazUsuario implements ObservadorInventario {
    
    @Override
    public void actualizar(String codigoLibro, String nuevoEstado) {
        System.out.println("🖥️ Actualizando interfaz: Libro " + codigoLibro + 
                          " ahora está " + nuevoEstado);
        // Aquí iría el código para actualizar la GUI real
        // Ej: labelEstado.setText(nuevoEstado);
    }
}