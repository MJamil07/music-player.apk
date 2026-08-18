package com.learning.music;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Handler;
import android.provider.MediaStore;
import android.view.View;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContentResolverCompat;
import androidx.core.content.ContextCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.learning.music.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView titleSong;
    ImageView nextSong , prevSong , playSong;
    ArrayList<MusicModel> songModel;
    RecyclerView views;
    MediaPlayer mediaPlayer;
    LinearLayout songView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        setContentView(R.layout.activity_main);

        songModel = new ArrayList<>();
        views = findViewById(R.id.views);
        songView = findViewById(R.id.songView);
        titleSong = findViewById(R.id.songTitle);
        nextSong = findViewById(R.id.nextSong);
        prevSong = findViewById(R.id.prevSong);
        playSong = findViewById(R.id.playSong);
        mediaPlayer = MyMediaPlayer.getInstance(); // Instance is Create only One Time
        titleSong.setSelected(true);

        MainActivity.this.runOnUiThread(new Runnable() {
            @Override
            public void run() {

                if(mediaPlayer.isPlaying()) {
                    playSong.setImageResource(R.drawable.ic_baseline_pause_24);
                    titleSong.setText(songModel.get(MyMediaPlayer.currentIndex).getTitle());
                } else {
                    playSong.setImageResource(R.drawable.ic_baseline_play_arrow_24);
                }
                new Handler().postDelayed(this , 200);
            }
        });

        playSong.setOnClickListener(view -> {

            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            } else {
                mediaPlayer.start();

            }
        });
        nextSong.setOnClickListener(view -> {
            if (MyMediaPlayer.currentIndex == songModel.size() - 1) {
                MyMediaPlayer.currentIndex = 0;
            }

            MyMediaPlayer.currentIndex++;
            mediaPlayer.reset();
            try {
                mediaPlayer.setDataSource(songModel.get(MyMediaPlayer.currentIndex).getPath());
                mediaPlayer.prepare();
                mediaPlayer.start();
            } catch (Exception e){
                Toast.makeText(this, "" + e, Toast.LENGTH_SHORT).show();
            }
        });
        prevSong.setOnClickListener(view -> {
            if (MyMediaPlayer.currentIndex == 0) {
                MyMediaPlayer.currentIndex = songModel.size() - 1;
            }

            MyMediaPlayer.currentIndex--;
            mediaPlayer.reset();
            try {
                mediaPlayer.setDataSource(songModel.get(MyMediaPlayer.currentIndex).getPath());
                mediaPlayer.prepare();
                mediaPlayer.start();
            } catch (Exception e){
                Toast.makeText(this, "" + e, Toast.LENGTH_SHORT).show();
            }
        });


        if(!checkPermission()) {
            requestPermission();
        } else {
            Toast.makeText(this, "Permission Granted", Toast.LENGTH_SHORT).show();
        }

        String[] projection = { MediaStore.Audio.Media.DATA , MediaStore.Audio.Media.TITLE , MediaStore.Audio.Media.DURATION   };

        String selection = MediaStore.Audio.Media.IS_MUSIC + "!=0";

        Cursor cursor = getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI , projection,selection,null , null );

        while(cursor.moveToNext()) {
            MusicModel music = new MusicModel(cursor.getString(0) , cursor.getString(1) , cursor.getString(2));
            if(new File(music.getPath()).exists()) {
                songModel.add(music);
            }
        }



        views.setLayoutManager(new LinearLayoutManager(this));
        views.setAdapter(new SongAdapder(songModel , getApplicationContext()));
    }

    boolean checkPermission() {
        int result = ContextCompat.checkSelfPermission(MainActivity.this , Manifest.permission.READ_EXTERNAL_STORAGE);
        return result == PackageManager.PERMISSION_GRANTED;
    }
    void requestPermission() {

//        if(ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this , Manifest.permission.READ_EXTERNAL_STORAGE))
//            Toast.makeText(this, "Please Allow Permissiom", Toast.LENGTH_SHORT).show();
//        else
            ActivityCompat.requestPermissions(MainActivity.this , new String[]{Manifest.permission.READ_EXTERNAL_STORAGE} , 123);
    }
}