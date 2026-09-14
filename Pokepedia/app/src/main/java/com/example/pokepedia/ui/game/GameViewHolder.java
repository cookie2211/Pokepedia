package com.example.pokepedia.ui.game;

import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.pokepedia.R;
import com.example.pokepedia.ui.pokemon.PokemonAdapter;

public class GameViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{
    TextView textView;
    GameAdapter.OnNoteListener onNoteListener;

    public GameViewHolder(View view, GameAdapter.OnNoteListener onNoteListener){
        super(view);
        this.textView = (TextView) view.findViewById(R.id.item);
        this.onNoteListener = onNoteListener;
        view.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        this.onNoteListener.onNoteClick(getAdapterPosition());
    }
}
