/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import java.io.BufferedInputStream;
import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;

/**
 *
 * @author April
 */
 class Sonido {

    private static Clip clipAmbiente;
    private static boolean ambienteActivo = false;

    // Inicia la música ambiente en bucle continuo
    public static void iniciarAmbiente(String ruta) {
        if (ambienteActivo) {
            return; // Ya está sonando
        }
        new Thread(() -> {
            try {
                InputStream is = Sonido.class.getResourceAsStream(ruta);
                if (is == null) {
                    System.err.println("No se encontró el audio ambiente: " + ruta);
                    return;
                }
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(new BufferedInputStream(is));
                clipAmbiente = AudioSystem.getClip();
                clipAmbiente.open(audioIn);
                clipAmbiente.loop(Clip.LOOP_CONTINUOUSLY);
                ambienteActivo = true;
            } catch (Exception e) {
                System.err.println("Error en audio ambiente: " + e.getMessage());
            }
        }).start();
    }

    // Reproduce un efecto corto, pausando el ambiente mientras dura el efecto
    public static void reproducir(String ruta) {
        new Thread(() -> {
            try {
                InputStream is = Sonido.class.getResourceAsStream(ruta);
                if (is == null) {
                    System.err.println("No se encontró el audio: " + ruta);
                    return;
                }

                // Pausa el sonido ambiente si está sonando
                if (clipAmbiente != null && clipAmbiente.isRunning()) {
                    clipAmbiente.stop();
                }

                AudioInputStream audioIn = AudioSystem.getAudioInputStream(new BufferedInputStream(is));
                Clip clip = AudioSystem.getClip();
                clip.open(audioIn);

                // Cuando el efecto termine, libera memoria y reanuda el ambiente
                clip.addLineListener(event -> {
                    if (event.getType() == LineEvent.Type.STOP) {
                        clip.close();
                        if (ambienteActivo && clipAmbiente != null && !clipAmbiente.isRunning()) {
                            clipAmbiente.loop(Clip.LOOP_CONTINUOUSLY);
                        }
                    }
                });

                clip.start();
            } catch (Exception e) {
                System.err.println("Error al reproducir sonido: " + e.getMessage());
            }
        }).start();
    }

}
