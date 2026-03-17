package com.mycompany.notatexto;

public class NotaTexto {
    public static void main(String[] args) {
        // Crear instancias del Modelo y la Vista
        Nota modelo = new Nota();
        VistaConsola vista = new VistaConsola();
        
        // Crear el Controlador pasándole el modelo y la vista
        Controlador controlador = new Controlador(modelo, vista);
        
        // Ejecutar el programa
        controlador.ejecutar();
    }
}
