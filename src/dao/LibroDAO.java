package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import modelo.Libro;
import singleton.ConexionBD;

/**
 * Clase para gestionar las operaciones CRUD de libros
 * @author Gianina Gaete
 * @version 1.0
 */
public class LibroDAO {
    private Connection conexion;
    
    // Constructor que recibe la conexión Singleton
    public LibroDAO() {
        this.conexion = ConexionBD.getInstancia().getConexion();
    }
    
    // Método INSERT - Registrar nuevo libro
    public boolean registrarLibro(Libro libro) {
        String sql = "INSERT INTO libros (titulo, autor, categoria, ano_publicacion, " +
                    "ejemplares_totales, ejemplares_disponibles, estado, isbn) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setString(1, libro.getTitulo());
            pstmt.setString(2, libro.getAutor());
            pstmt.setString(3, libro.getCategoria());
            pstmt.setInt(4, libro.getAnoPublicacion());
            pstmt.setInt(5, libro.getEjemplaresTotales());
            pstmt.setInt(6, libro.getEjemplaresDisponibles());
            pstmt.setString(7, libro.getEstado());
            pstmt.setString(8, libro.getIsbn());
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("✗ Error al registrar libro: " + e.getMessage());
            return false;
        }
    }
    
    // Método SELECT - Obtener todos los libros
    public List<Libro> obtenerTodosLosLibros() {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM libros ORDER BY titulo";
        
        try {
            Statement stmt = conexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Libro libro = new Libro(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("categoria"),
                    rs.getInt("ano_publicacion"),
                    rs.getInt("ejemplares_totales"),
                    rs.getInt("ejemplares_disponibles"),
                    rs.getString("estado"),
                    rs.getString("isbn")
                );
                libros.add(libro);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.out.println("✗ Error al obtener libros: " + e.getMessage());
        }
        
        return libros;
    }
    
    // Método UPDATE - Registrar préstamo
    public boolean registrarPrestamo(int idLibro) {
        String sql = "UPDATE libros SET ejemplares_disponibles = ejemplares_disponibles - 1, " +
                    "estado = CASE WHEN ejemplares_disponibles - 1 = 0 THEN 'PRESTADO' " +
                    "ELSE estado END WHERE id = ? AND ejemplares_disponibles > 0";
        
        try {
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setInt(1, idLibro);
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("✗ Error al registrar préstamo: " + e.getMessage());
            return false;
        }
    }
    
    // Método UPDATE - Registrar devolución
    public boolean registrarDevolucion(int idLibro) {
        String sql = "UPDATE libros SET ejemplares_disponibles = ejemplares_disponibles + 1, " +
                    "estado = 'DISPONIBLE' WHERE id = ?";
        
        try {
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setInt(1, idLibro);
            
            int filasAfectadas = pstmt.executeUpdate();
            pstmt.close();
            
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("✗ Error al registrar devolución: " + e.getMessage());
            return false;
        }
    }
}