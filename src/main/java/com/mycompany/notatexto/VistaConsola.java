package com.mycompany.notatexto;

import java.util.Scanner;

public class VistaConsola {
    private final Scanner scanner;
    
    // Constructor
    public VistaConsola() {
        scanner = new Scanner(System.in);
    }
    
    // Método para pedir la nota al usuario
    public int pedirNota() {
        System.out.print("Ingrese una nota entre 0 y 10: ");
        return scanner.nextInt();
    }
    
    // Método para mostrar el resultado
    public void mostrarResultado(String notaTexto) {
        System.out.println("La nota en texto es: " + notaTexto);
    }
    
    // Método para mostrar mensaje de error
    public void mostrarError(String mensaje) {
        System.out.println("Error: " + mensaje);
    }
    
    // Cerrar el scanner
    public void cerrar() {
        scanner.close();
    }
}


