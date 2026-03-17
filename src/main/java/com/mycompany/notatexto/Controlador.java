package com.mycompany.notatexto;

public class Controlador {
    private Nota modelo;
    private VistaConsola vista;
    
    // Constructor
    public Controlador(Nota modelo, VistaConsola vista) {
        this.modelo = modelo;
        this.vista = vista;
    }
    
    // Método principal que coordina la lógica
    public void ejecutar() {
        // Pedir la nota al usuario
        int notaIngresada = vista.pedirNota();
        
        // Validar que esté en el rango correcto
        if (notaIngresada < 0 || notaIngresada > 10) {
            vista.mostrarError("La nota debe estar entre 0 y 10");
            return;
        }
        
        // Establecer el valor en el modelo
        modelo.setValor(notaIngresada);
        
        // Obtener la conversión a texto
        String notaEnTexto = modelo.convertirATexto();
        
        // Mostrar el resultado
        vista.mostrarResultado(notaEnTexto);
        
        // Cerrar recursos
        vista.cerrar();
    }
}
