package com.learning.music;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class Player extends AppCompatActivity {

    TextView title;
    ImageView next , prev , pause , logo;
    ArrayList<MusicModel> model;
    MusicModel currentSong;
    int x = 0;
    MediaPlayer media;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        title = findViewById(R.id.titleTv);
        next = findViewById(R.id.next);
        prev = findViewById(R.id.prev);
        pause = findViewById(R.id.play);
        logo = findViewById(R.id.logo);
        title.setSelected(true);
        model = (ArrayList<MusicModel>) getIntent().getSerializableExtra("SONGLIST");
        setResource();

        Player.this.runOnUiThread(new Runnable() {
            @Override
            public void run() {

                if (media.isPlaying()) {
                    logo.setRotation(x++);
                }
            new Handler().postDelayed(this , 100);
            }
        });
    }

    private void setResource() {

        currentSong = model.get(MyMediaPlayer.currentIndex);

        title.setText(currentSong.getTitle());

        next.setOnClickListener(view -> playNext());
        prev.setOnClickListener(view -> playPrev());
        pause.setOnClickListener(view -> playPause());


        playsong();
    }

    protected void playPrev() {

        if (MyMediaPlayer.currentIndex == 0) {
            MyMediaPlayer.currentIndex = model.size() - 1;
        }

        MyMediaPlayer.currentIndex--;
        setResource();
    }

    private void playPause() {

        if(media.isPlaying()) {
            media.pause();
            pause.setImageResource(R.drawable.ic_baseline_play_arrow_24);
        }else {
            media.start();
            pause.setImageResource(R.drawable.ic_baseline_pause_24);

        }
    }

    protected void playNext() {

        if (MyMediaPlayer.currentIndex == model.size()) {
            MyMediaPlayer.currentIndex = 0;
        }

        MyMediaPlayer.currentIndex++;
        setResource();
    }

    private void playsong() {

        media = MyMediaPlayer.getInstance();

        media.reset();
        try {
            media.setDataSource(currentSong.getPath());
            media.prepare();
            media.start();
            media.setLooping(true);
        } catch (Exception e) {
            Toast.makeText(this, "" + e, Toast.LENGTH_SHORT).show();
        }
    }
}


