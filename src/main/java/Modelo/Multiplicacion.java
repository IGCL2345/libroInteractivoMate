/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author April
 */
public class Multiplicacion extends Operaciones {

    private String[] preguntas = {};

    private int[] respuestas = {};

    @Override
    public int calcularResultado(int a, int b) {
        return a * b;
    }

    @Override
    public String obtenerInformacion(int a, int b) {
        return "¡Multiplicar es sumar grupos iguales rápido! \n"
                + "\n"
                + "Imagina que tienes 2 platos y en cada plato hay 4 galletas \n"
                + "\n"
                + "En vez de contar una por una (4 + 4), dices:\n"
                + "2 veces 4 es igual a 8. (2 × 4) = 8";
    }

    public String getPreguntas(int posicion) {
        return preguntas[posicion];
    }

    public int getRespuestas(int posicion) {
        return respuestas[posicion];
    }

    public int cantidadPreguntas() {
        return preguntas.length;
    }
}
