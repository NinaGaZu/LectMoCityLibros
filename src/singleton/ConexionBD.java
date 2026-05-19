package singleton;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase Singleton para la conexión a la base de datos
 * Garantiza una única instancia de conexión en todo el sistema
 * @author Gianina Gaete
 * @version 1.0
 */
public class ConexionBD {
    
    // Instancia única de la clase (Singleton)
    private static ConexionBD instancia;
    
    // Atributos de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/biblioteca_db";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "FamGaZu05";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    
    private Connection conexion;
    
    // Constructor privado - evita instanciación externa (Singleton)
    private ConexionBD() {
        try {
            Class.forName(DRIVER);
            this.conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("✓ Singleton ConexionBD inicializado");
        } catch (ClassNotFoundException e) {
            System.out.println("✗ Error: Controlador JDBC no encontrado");
            System.out.println("Detalle: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("✗ Error: No se pudo establecer la conexión");
            System.out.println("Detalle: " + e.getMessage());
        }
    }
    
    // Método estático para obtener la instancia única (Singleton)
    public static ConexionBD getInstancia() {
        if (instancia == null) {
            synchronized (ConexionBD.class) {
                if (instancia == null) {
                    instancia = new ConexionBD();
                }
            }
        }
        return instancia;
    }
    
    // Método para obtener la conexión
    public Connection getConexion() {
        return this.conexion;
    }
    
    // Método para cerrar conexión
    public void cerrarConexion() {
        try {
            if (this.conexion != null && !this.conexion.isClosed()) {
                this.conexion.close();
                System.out.println("✓ Conexión cerrada correctamente");
            }
        } catch (SQLException e) {
            System.out.println("✗ Error al cerrar la conexión: " + e.getMessage());
        }
    }
    
    // Método para verificar si hay conexión activa
    public boolean hayConexion() {
        try {
            return this.conexion != null && !this.conexion.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}