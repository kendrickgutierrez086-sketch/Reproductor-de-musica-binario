/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package larpplayer_kendrick;

/**Laboratorio de programacion II
 * Reproductor de musica, por ahora solo de archivos .wav
 *
 * Kendrick Joad Gutierrez Maldonado 22611069
 */
public class LarpPlayer_Kendrick {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
        new VentanaMusic().setVisible(true);
    });
        
    }
    
}
