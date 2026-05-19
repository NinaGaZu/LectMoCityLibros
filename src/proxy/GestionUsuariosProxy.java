package proxy;

/**
 * Proxy para control de acceso y seguridad en la gestión de usuarios
 * Implementa auditoría, validación de permisos y encriptación
 * @author Gianina Gaete
 * @version 1.0
 */
public class GestionUsuariosProxy implements GestionUsuarios {
    
    private GestionUsuariosReal gestionReal;
    private String rolUsuario;
    
    /**
     * Constructor del Proxy
     * @param rolUsuario Rol del usuario que solicita la operación
     */
    public GestionUsuariosProxy(String rolUsuario) {
        this.gestionReal = new GestionUsuariosReal();
        this.rolUsuario = rolUsuario;
    }
    
    @Override
    public void consultarDatosUsuario(String idUsuario) {
        if (tienePermiso("CONSULTAR")) {
            System.out.println("[AUDITORÍA] Usuario " + rolUsuario + 
                              " consultó datos de " + idUsuario);
            gestionReal.consultarDatosUsuario(idUsuario);
        } else {
            System.out.println("✗ Acceso denegado: Sin permiso de consulta");
        }
    }
    
    @Override
    public void modificarDatosUsuario(String idUsuario, String datos) {
        if (tienePermiso("MODIFICAR")) {
            System.out.println("[AUDITORÍA] Usuario " + rolUsuario + 
                              " modificó datos de " + idUsuario);
            // Encriptar datos sensibles antes de guardar
            String datosEncriptados = encriptarDatos(datos);
            gestionReal.modificarDatosUsuario(idUsuario, datosEncriptados);
        } else {
            System.out.println("✗ Acceso denegado: Sin permiso de modificación");
        }
    }
    
    @Override
    public void eliminarUsuario(String idUsuario) {
        if (tienePermiso("ELIMINAR")) {
            System.out.println("[AUDITORÍA] Usuario " + rolUsuario + 
                              " eliminó usuario " + idUsuario);
            gestionReal.eliminarUsuario(idUsuario);
        } else {
            System.out.println("✗ Acceso denegado: Sin permiso de eliminación");
        }
    }
    
    /**
     * Verifica si el rol del usuario tiene permiso para la operación
     * @param operacion Nombre de la operación a verificar
     * @return true si tiene permiso, false en caso contrario
     */
    private boolean tienePermiso(String operacion) {
        switch (rolUsuario) {
            case "ADMINISTRADOR":
                return true; // Todos los permisos
            case "BIBLIOTECARIO":
                return !operacion.equals("ELIMINAR"); // Sin eliminar
            case "USUARIO":
                return operacion.equals("CONSULTAR"); // Solo consultar
            default:
                return false;
        }
    }
    
    /**
     * Simula encriptación de datos sensibles
     * @param datos Datos originales a encriptar
     * @return Datos encriptados
     */
    private String encriptarDatos(String datos) {
        // En producción, usar algoritmos reales como AES o bcrypt
        return "ENC:" + datos;
    }
}