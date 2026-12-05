/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package larpplayer_kendrick;
import java.io.File;
/**
 *
 * @author kendr
 */

import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import java.io.File;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;



public class Player {
    private Clip clip;
    private long posicionPausa=0;
    private boolean pausado=false;
    private String rutaActual="";

    //inicio
    public boolean play(String ruta) {
        try {
            if(pausado && clip!=null && ruta.equals(rutaActual)) {
                clip.setMicrosecondPosition(posicionPausa);
                clip.start();
                pausado=false;
                return true;
                
            }
            stop();
            File archivo=new File(ruta);
            AudioInputStream audio=AudioSystem.getAudioInputStream(archivo);
            clip=AudioSystem.getClip();
            clip.open(audio);
            clip.start();
            rutaActual=ruta;
            pausado=false;
            posicionPausa=0;
            return true;
        } catch(UnsupportedAudioFileException|IOException|LineUnavailableException e) {
            System.out.println("Error al reproducir:"+e.getMessage());
            return false;
        }
    }
    //pausa
    public void pause() {
        if(clip!=null && clip.isRunning()) {
            posicionPausa=clip.getMicrosecondPosition();
            clip.stop();
            pausado=true;
        }}

    
    
    //reset
    public void stop() {
        if(clip!=null) {
            clip.stop();
            clip.close();
            clip=null;
        }
        posicionPausa=0;
        pausado=false;
        rutaActual="";
    }

    public boolean estaReproduciendo() {
        return clip!=null&&clip.isRunning();
    }
    public boolean estaPausado() {
        return pausado;
    }
    public String getRutaActual() {
        return rutaActual;
    }
}
