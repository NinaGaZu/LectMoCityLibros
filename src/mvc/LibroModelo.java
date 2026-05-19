package mvc;  // ← Declaración del package al inicio

public class LibroModelo {
    private String codigo;
    private String titulo;
    private String autor;
    private String estado;
    
    public LibroModelo(String codigo, String titulo, String autor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.estado = "DISPONIBLE";
    }
    
    public boolean prestar() {
        if (estado.equals("DISPONIBLE")) {
            estado = "PRESTADO";
            return true;
        }
        return false;
    }
    
    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getEstado() { return estado; }
}