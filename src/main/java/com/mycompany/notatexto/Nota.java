package com.mycompany.notatexto;

public class Nota {
    private int valor;
    
    // Constructor
    public Nota() {
        this.valor = 0;
    }
    
    // Getter
    public int getValor() {
        return valor;
    }
    
    // Setter
    public void setValor(int valor) {
        this.valor = valor;
    }
    
    // Método para convertir número a texto
    public String convertirATexto() {
        switch(valor) {
            case 0:
                return "cero";
            case 1:
                return "uno";
            case 2:
                return "dos";
            case 3:
                return "tres";
            case 4:
                return "cuatro";
            case 5:
                return "cinco";
            case 6:
                return "seis";
            case 7:
                return "siete";
            case 8:
                return "ocho";
            case 9:
                return "nueve";
            case 10:
                return "diez";
            default:
                return "valor inválido";
        }
    }
}
