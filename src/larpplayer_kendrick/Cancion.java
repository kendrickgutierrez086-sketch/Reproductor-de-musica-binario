/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package larpplayer_kendrick;

/**
 *
 * @author kendr
 */

import java.io.Serializable;

public class Cancion implements Serializable {
    

    private static final long serialVersionUID=1L;

    private String nombre;
    private String artista;
    private String genero;
    private long duracionSegundos;
    private String rutaArchivo;
    private String rutaImagen;

    public Cancion(String nombre, String artista, String genero, long duracionSegundos, String rutaArchivo, String rutaImagen) {
        this.nombre=nombre;
        this.artista=artista;
        this.genero=genero;
        this.duracionSegundos=duracionSegundos;
        this.rutaArchivo=rutaArchivo;
        this.rutaImagen=rutaImagen;
    }

    public String getNombre() {
        return nombre;
    }

    public String getArtista() {
        return artista;
    }

    public String getGenero() {
        return genero;
    }

    public long getDuracionSegundos() {
        return duracionSegundos;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public String getDuracionFormato() {
        long min=duracionSegundos/60;
        long seg=duracionSegundos%60;
        return min+":"+(seg<10?"0":"")+seg;
    }

    @Override
    public String toString() {
        return nombre+" - "+artista+" ["+getDuracionFormato()+"]";
    }
    
}
