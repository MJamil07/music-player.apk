package com.learning.music;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SongAdapder extends RecyclerView.Adapter<SongAdapder.ViewHolder> {

    ArrayList<MusicModel> model;
    Context context;

    public SongAdapder(ArrayList<MusicModel> model, Context context) {
        this.model = model;
        this.context = context;
    }

    @NonNull
    @Override
    public SongAdapder.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
       View view = LayoutInflater.from(context).inflate(R.layout.music_rv , parent , false);
       return  new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SongAdapder.ViewHolder holder, @SuppressLint("RecyclerView") int position) {

        MusicModel songModel = model.get(position);

        holder.title.setText(songModel.getTitle());

        if(MyMediaPlayer.currentIndex == position) {
            holder.title.setTextColor(Color.parseColor("#1C7C29"));
        }else {
            holder.title.setTextColor(Color.parseColor("#ffffff"));
        }


        holder.itemView.setOnClickListener(view -> {

            MyMediaPlayer.getInstance().reset();
            MyMediaPlayer.currentIndex = position;
            Intent intent = new Intent(context , Player.class);
            intent.putExtra("SONGLIST" , model);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return model.size();
    }

    public  class ViewHolder extends RecyclerView.ViewHolder{
        ImageView image;
        TextView title;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.image);
            title = itemView.findViewById(R.id.title);

        }
    }
}
