/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author April
 */
public class Suma extends Operaciones {

    private String[] preguntas = {};

    private int[] respuestas = {};

    @Override
    public int calcularResultado(int a, int b) {
        return a + b;
    }

    @Override
    public String obtenerInformacion(int a, int b) {

        return "¡Sumar es juntar cosas para saber cuántas hay en total! \n"
                + "\n"
                + "Imagina que tienes 6 galletas \n"
                + "y te regalan 2 más \n"
                + "\n"
                + "Si las cuentas todas juntas: 6, 7, 8.\n"
                + "¡Tienes 8 galletas! (6 + 2) = 8";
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
