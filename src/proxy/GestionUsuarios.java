package proxy;

/**
 * Interfaz que define las operaciones de gestión de usuarios
 * @author Gianina Gaete
 * @version 1.0
 */
public interface GestionUsuarios {
    
    /**
     * Consulta los datos de un usuario
     * @param idUsuario Identificador del usuario
     */
    void consultarDatosUsuario(String idUsuario);
    
    /**
     * Modifica los datos de un usuario
     * @param idUsuario Identificador del usuario
     * @param datos Nuevos datos a guardar
     */
    void modificarDatosUsuario(String idUsuario, String datos);
    
    /**
     * Elimina un usuario del sistema
     * @param idUsuario Identificador del usuario a eliminar
     */
    void eliminarUsuario(String idUsuario);
}