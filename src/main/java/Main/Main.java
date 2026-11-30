/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Controlador.ControladorMate;
import javax.swing.SwingUtilities;


/**
 *
 * @author April
 */
public class Main {
    public static void main(String[] args) {
        // cambio, Swing no es seguro para múltiples hilos (thread-safe) toda creación y actualización de la interfaz gráfica debe ejecutarse en el Event Dispatch Thread (EDT).
        SwingUtilities.invokeLater(() -> {
            new ControladorMate().inicio();
        });
    }
}
