package observer;

/**
 * Observador concreto: Envía notificaciones cuando un libro está disponible
 * @author Gianina Gaete
 * @version 1.0
 */
public class SistemaNotificaciones implements ObservadorInventario {
    
    @Override
    public void actualizar(String codigoLibro, String nuevoEstado) {
        if (nuevoEstado.equals("DISPONIBLE")) {
            System.out.println("🔔 Enviando notificación: Libro " + codigoLibro + 
                              " disponible para reserva");
            // Aquí iría el código para enviar email/SMS real
        }
    }
}