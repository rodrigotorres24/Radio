package com.example.pruebas.ui.theme;

import android.media.AudioManager;
import android.media.MediaPlayer;
import android.widget.Toast;
import java.io.IOException;

public class Radio {

    String NOMBRE;

    String URL = "https://onlineradiobox.com/mx/caferomanticoradio/?cs=mx.caferomanticoradio&played=1";

    MediaPlayer mediaPlayer;

    private boolean isPrepared = false;

    private String[] radios = new String[1000];

    private int indiceradio = 0;


    public Radio(String nombre, String url) {
        this.NOMBRE = nombre;
        this.URL = url;

    }

    public String getNOMBRE() {

        return NOMBRE;
    }

    public void setNOMBRE(String nombre) {

        this.NOMBRE = nombre;
    }


    public void Play(String Url) {
        try {
            if (mediaPlayer != null) {
                mediaPlayer.reset();
            } else {
                mediaPlayer = new MediaPlayer();
            }

           mediaPlayer.setDataSource(Url);
            mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mediaPlayer.prepareAsync();

            mediaPlayer.setOnPreparedListener(mediaPlayer1 -> mediaPlayer.start());



        } catch (Exception e) {
               e.printStackTrace();
        }
    }

        public void stopRadio() {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {

                mediaPlayer.stop();
                mediaPlayer.release();
                mediaPlayer = null;
                isPrepared = false;

            }

        }

        public void Next(){
               String urls = radios[indiceradio];
               Play(urls);

               indiceradio++;

               if (indiceradio >= radios.length){
                   indiceradio = 0;
               } else {

               }
        }

        public void Reanudar(){


        }

    }



