package proxy;


/**
 * Clase principal para probar la implementación del patrón Proxy
 * @author Gianina Gaete
 * @version 1.0
 */
public class TestProxy {
    
    public static void main(String[] args) {
        System.out.println("=== PRUEBA DEL PATRÓN PROXY ===\n");
        
        // Prueba 1: Usuario con rol ADMINISTRADOR
        System.out.println("--- Rol: ADMINISTRADOR ---");
        GestionUsuarios admin = new GestionUsuariosProxy("ADMINISTRADOR");
        admin.consultarDatosUsuario("U001");
        admin.modificarDatosUsuario("U001", "Nuevo correo: admin@biblioteca.cl");
        admin.eliminarUsuario("U999");
        
        System.out.println();
        
        // Prueba 2: Usuario con rol BIBLIOTECARIO
        System.out.println("--- Rol: BIBLIOTECARIO ---");
        GestionUsuarios bibliotecario = new GestionUsuariosProxy("BIBLIOTECARIO");
        bibliotecario.consultarDatosUsuario("U002");
        bibliotecario.modificarDatosUsuario("U002", "Teléfono actualizado");
        bibliotecario.eliminarUsuario("U003"); // Debería ser denegado
        
        System.out.println();
        
        // Prueba 3: Usuario con rol USUARIO
        System.out.println("--- Rol: USUARIO ---");
        GestionUsuarios usuario = new GestionUsuariosProxy("USUARIO");
        usuario.consultarDatosUsuario("U001"); // Permitido
        usuario.modificarDatosUsuario("U001", "Intento de modificación"); // Denegado
        usuario.eliminarUsuario("U001"); // Denegado
        
        System.out.println("\n=== FIN DE LA PRUEBA ===");
    }
}