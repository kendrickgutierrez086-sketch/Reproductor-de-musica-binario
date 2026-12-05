/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package larpplayer_kendrick;

/**
 *
 * @author kendr
 */
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;

import javax.sound.sampled.UnsupportedAudioFileException;

public class GesWAV {
    

    private final String rutaBinario="playlist.dat";
    public void guardarLista(ArrayList<Cancion> lista) {
        try(ObjectOutputStream salida=new ObjectOutputStream(new FileOutputStream(rutaBinario))) {
            salida.writeObject(lista);
        } catch(IOException e) {
            System.out.println("Error al guardar la lista: "+e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public ArrayList<Cancion> cargarLista() {
        File archivo=new File(rutaBinario);
        if(!archivo.exists()) {
            return new ArrayList<>();
        }
        try(ObjectInputStream entrada=new ObjectInputStream(new FileInputStream(archivo))) {
            return (ArrayList<Cancion>) entrada.readObject();
        } catch(IOException|ClassNotFoundException e) {
            System.out.println("Error al cargar: "+e.getMessage());
            return new ArrayList<>();
        }
    }

    //cuanto dura el archivo de musica en segundos?
    public long obtenerDuracion(File wav) {
        try(AudioInputStream audio=AudioSystem.getAudioInputStream(wav)) {
            AudioFormat formato=audio.getFormat();
            long frames=audio.getFrameLength();
            return (long) (frames/formato.getFrameRate());
        } catch(UnsupportedAudioFileException|IOException e) {
            System.out.println("Error al leer la duracion: "+e.getMessage());
            return 0;
        }
    }

    //el archivo es wav?
    public boolean esWAV(File archivo) {
        return archivo.getName().toLowerCase().endsWith(".wav");
    }
    
}
