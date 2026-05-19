package mvc;

public class LibroControlador {
    private LibroModelo modelo;
    private LibroVista vista;
    
    public LibroControlador(LibroModelo modelo, LibroVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }
    
    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            vista.mostrarLibro(modelo.getTitulo(), modelo.getAutor(), modelo.getEstado());
            String opcion = vista.solicitarAccion();
            
            switch (opcion) {
                case "1":
                    if (modelo.prestar()) {
                        System.out.println("✓ Préstamo exitoso");
                    } else {
                        System.out.println("✗ Libro no disponible");
                    }
                    break;
                case "2":
                    System.out.println("✓ Devolución registrada");
                    break;
                case "3":
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }
}