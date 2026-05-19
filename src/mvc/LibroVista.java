package mvc;

import java.util.Scanner;  // ← Import necesario

public class LibroVista {
    
    public void mostrarLibro(String titulo, String autor, String estado) {
        System.out.println("=== INFORMACIÓN DEL LIBRO ===");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Estado: " + estado);
        System.out.println("=============================");
    }
    
    public String solicitarAccion() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Prestar  2. Devolver  3. Salir");
        System.out.print("Seleccione opción: ");
        return scanner.nextLine();
    }
}