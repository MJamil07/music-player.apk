package com.learning.music;

import android.media.MediaPlayer;


public class MyMediaPlayer extends Player {

    static MediaPlayer instance;

    static MediaPlayer getInstance() {
        if (instance == null) {
            instance = new MediaPlayer();
        }
        return instance;
    }

    static void next(){
        new Player().playNext();
    }

    static void prev(){
        new Player().playPrev();
    }

    static  int currentIndex = 0;
}
