package proxy;

/**
 * Implementación real del servicio de gestión de usuarios
 * Accede directamente a la base de datos
 * @author Gianina Gaete
 * @version 1.0
 */
public class GestionUsuariosReal implements GestionUsuarios {
    
    @Override
    public void consultarDatosUsuario(String idUsuario) {
        System.out.println("Consultando datos del usuario: " + idUsuario);
        // Aquí iría el acceso real a la base de datos
        // Ej: SELECT * FROM usuarios WHERE id = ?
    }
    
    @Override
    public void modificarDatosUsuario(String idUsuario, String datos) {
        System.out.println("Modificando datos del usuario: " + idUsuario);
        // Aquí iría la actualización real en base de datos
        // Ej: UPDATE usuarios SET datos = ? WHERE id = ?
    }
    
    @Override
    public void eliminarUsuario(String idUsuario) {
        System.out.println("Eliminando usuario: " + idUsuario);
        // Aquí iría la eliminación real de la base de datos
        // Ej: DELETE FROM usuarios WHERE id = ?
    }
}