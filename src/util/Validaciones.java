package util;

/**
 * Clase utilitaria para validaciones del sistema
 * @author Gianina Gaete
 * @version 1.0
 */
public class Validaciones {
    
    public static boolean campoNoVacio(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
    
    public static boolean numeroPositivo(int numero) {
        return numero > 0;
    }
    
    public static boolean validarISBN(String isbn) {
        if (isbn == null) return false;
        String isbnLimpio = isbn.replace("-", "").replace(" ", "");
        return isbnLimpio.length() == 10 || isbnLimpio.length() == 13;
    }
    
    public static boolean validarAno(int ano) {
        int anoActual = 2026;
        return ano >= 1000 && ano <= anoActual;
    }
}