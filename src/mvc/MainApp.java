package mvc;

public class MainApp {
    public static void main(String[] args) {
        // Crear instancias de Modelo y Vista
        LibroModelo modelo = new LibroModelo("L001", "Introducción a Java", "Autor A");
        LibroVista vista = new LibroVista();
        
        // Crear Controlador y iniciar
        LibroControlador controlador = new LibroControlador(modelo, vista);
        controlador.iniciar();
    }
}